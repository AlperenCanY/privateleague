/*      */ package com.badlogic.gdx.utils;
/*      */ 
/*      */ import com.badlogic.gdx.files.FileHandle;
/*      */ import com.badlogic.gdx.utils.reflect.ArrayReflection;
/*      */ import com.badlogic.gdx.utils.reflect.ClassReflection;
/*      */ import com.badlogic.gdx.utils.reflect.Constructor;
/*      */ import com.badlogic.gdx.utils.reflect.Field;
/*      */ import com.badlogic.gdx.utils.reflect.ReflectionException;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.Reader;
/*      */ import java.io.StringWriter;
/*      */ import java.io.Writer;
/*      */ import java.security.AccessControlException;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Arrays;
/*      */ import java.util.Collection;
/*      */ import java.util.Collections;
/*      */ import java.util.HashMap;
/*      */ import java.util.Map;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class Json
/*      */ {
/*      */   private static final boolean debug = false;
/*      */   private JsonWriter writer;
/*   50 */   private String typeName = "class";
/*      */   private boolean usePrototypes = true;
/*      */   private JsonWriter.OutputType outputType;
/*      */   private boolean quoteLongValues;
/*      */   private boolean ignoreUnknownFields;
/*      */   private boolean ignoreDeprecated;
/*      */   private boolean readDeprecated;
/*      */   private boolean enumNames = true;
/*      */   private boolean sortFields;
/*      */   private Serializer defaultSerializer;
/*   60 */   private final ObjectMap<Class, OrderedMap<String, FieldMetadata>> typeToFields = new ObjectMap<>();
/*   61 */   private final ObjectMap<String, Class> tagToClass = new ObjectMap<>();
/*   62 */   private final ObjectMap<Class, String> classToTag = new ObjectMap<>();
/*   63 */   private final ObjectMap<Class, Serializer> classToSerializer = new ObjectMap<>();
/*   64 */   private final ObjectMap<Class, Object[]> classToDefaultValues = (ObjectMap)new ObjectMap<>();
/*   65 */   private final Object[] equals1 = new Object[] { null }, equals2 = new Object[] { null };
/*      */   
/*      */   public Json() {
/*   68 */     this.outputType = JsonWriter.OutputType.minimal;
/*      */   }
/*      */   
/*      */   public Json(JsonWriter.OutputType outputType) {
/*   72 */     this.outputType = outputType;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setIgnoreUnknownFields(boolean ignoreUnknownFields) {
/*   78 */     this.ignoreUnknownFields = ignoreUnknownFields;
/*      */   }
/*      */   
/*      */   public boolean getIgnoreUnknownFields() {
/*   82 */     return this.ignoreUnknownFields;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setIgnoreDeprecated(boolean ignoreDeprecated) {
/*   89 */     this.ignoreDeprecated = ignoreDeprecated;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setReadDeprecated(boolean readDeprecated) {
/*   96 */     this.readDeprecated = readDeprecated;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setOutputType(JsonWriter.OutputType outputType) {
/*  102 */     this.outputType = outputType;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setQuoteLongValues(boolean quoteLongValues) {
/*  108 */     this.quoteLongValues = quoteLongValues;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setEnumNames(boolean enumNames) {
/*  114 */     this.enumNames = enumNames;
/*      */   }
/*      */ 
/*      */   
/*      */   public void addClassTag(String tag, Class type) {
/*  119 */     this.tagToClass.put(tag, type);
/*  120 */     this.classToTag.put(type, tag);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public Class getClass(String tag) {
/*  125 */     return this.tagToClass.<String>get(tag);
/*      */   }
/*      */   
/*      */   @Null
/*      */   public String getTag(Class<?> type) {
/*  130 */     return this.classToTag.<Class<?>>get(type);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setTypeName(@Null String typeName) {
/*  137 */     this.typeName = typeName;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setDefaultSerializer(@Null Serializer defaultSerializer) {
/*  142 */     this.defaultSerializer = defaultSerializer;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public <T> void setSerializer(Class<T> type, Serializer<T> serializer) {
/*  148 */     this.classToSerializer.put(type, serializer);
/*      */   }
/*      */   
/*      */   public <T> Serializer<T> getSerializer(Class<T> type) {
/*  152 */     return this.classToSerializer.<Class<T>>get(type);
/*      */   }
/*      */ 
/*      */   
/*      */   public void setUsePrototypes(boolean usePrototypes) {
/*  157 */     this.usePrototypes = usePrototypes;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void setElementType(Class type, String fieldName, Class elementType) {
/*  163 */     FieldMetadata metadata = getFields(type).get(fieldName);
/*  164 */     if (metadata == null) throw new SerializationException("Field not found: " + fieldName + " (" + type.getName() + ")"); 
/*  165 */     metadata.elementType = elementType;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void setDeprecated(Class type, String fieldName, boolean deprecated) {
/*  172 */     FieldMetadata metadata = getFields(type).get(fieldName);
/*  173 */     if (metadata == null) throw new SerializationException("Field not found: " + fieldName + " (" + type.getName() + ")"); 
/*  174 */     metadata.deprecated = deprecated;
/*      */   }
/*      */ 
/*      */   
/*      */   public void setSortFields(boolean sortFields) {
/*  179 */     this.sortFields = sortFields;
/*      */   }
/*      */   
/*      */   private OrderedMap<String, FieldMetadata> getFields(Class<?> type) {
/*  183 */     OrderedMap<String, FieldMetadata> fields = this.typeToFields.<Class<?>>get(type);
/*  184 */     if (fields != null) return fields;
/*      */     
/*  186 */     Array<Class<?>> classHierarchy = new Array<>();
/*  187 */     Class<?> nextClass = type;
/*  188 */     while (nextClass != Object.class) {
/*  189 */       classHierarchy.add(nextClass);
/*  190 */       nextClass = nextClass.getSuperclass();
/*      */     } 
/*  192 */     ArrayList<Field> allFields = new ArrayList<>();
/*  193 */     for (int i = classHierarchy.size - 1; i >= 0; i--) {
/*  194 */       Collections.addAll(allFields, ClassReflection.getDeclaredFields(classHierarchy.get(i)));
/*      */     }
/*  196 */     OrderedMap<String, FieldMetadata> nameToField = new OrderedMap<>(allFields.size());
/*  197 */     for (int j = 0, n = allFields.size(); j < n; j++) {
/*  198 */       Field field = allFields.get(j);
/*      */       
/*  200 */       if (!field.isTransient() && 
/*  201 */         !field.isStatic() && 
/*  202 */         !field.isSynthetic()) {
/*      */         
/*  204 */         if (!field.isAccessible()) {
/*      */           try {
/*  206 */             field.setAccessible(true);
/*  207 */           } catch (AccessControlException ex) {}
/*      */         }
/*      */ 
/*      */ 
/*      */         
/*  212 */         nameToField.put(field.getName(), new FieldMetadata(field));
/*      */       } 
/*  214 */     }  if (this.sortFields) nameToField.keys.sort(); 
/*  215 */     this.typeToFields.put(type, nameToField);
/*  216 */     return nameToField;
/*      */   }
/*      */   
/*      */   public String toJson(@Null Object object) {
/*  220 */     return toJson(object, (object == null) ? null : object.getClass(), (Class)null);
/*      */   }
/*      */   
/*      */   public String toJson(@Null Object object, @Null Class knownType) {
/*  224 */     return toJson(object, knownType, (Class)null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public String toJson(@Null Object object, @Null Class knownType, @Null Class elementType) {
/*  230 */     StringWriter buffer = new StringWriter();
/*  231 */     toJson(object, knownType, elementType, buffer);
/*  232 */     return buffer.toString();
/*      */   }
/*      */   
/*      */   public void toJson(@Null Object object, FileHandle file) {
/*  236 */     toJson(object, (object == null) ? null : object.getClass(), (Class)null, file);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toJson(@Null Object object, @Null Class knownType, FileHandle file) {
/*  241 */     toJson(object, knownType, (Class)null, file);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void toJson(@Null Object object, @Null Class knownType, @Null Class elementType, FileHandle file) {
/*  247 */     Writer writer = null;
/*      */     try {
/*  249 */       writer = file.writer(false, "UTF-8");
/*  250 */       toJson(object, knownType, elementType, writer);
/*  251 */     } catch (Exception ex) {
/*  252 */       throw new SerializationException("Error writing file: " + file, ex);
/*      */     } finally {
/*  254 */       StreamUtils.closeQuietly(writer);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void toJson(@Null Object object, Writer writer) {
/*  259 */     toJson(object, (object == null) ? null : object.getClass(), (Class)null, writer);
/*      */   }
/*      */ 
/*      */   
/*      */   public void toJson(@Null Object object, @Null Class knownType, Writer writer) {
/*  264 */     toJson(object, knownType, (Class)null, writer);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void toJson(@Null Object object, @Null Class knownType, @Null Class elementType, Writer writer) {
/*  270 */     setWriter(writer);
/*      */     try {
/*  272 */       writeValue(object, knownType, elementType);
/*      */     } finally {
/*  274 */       StreamUtils.closeQuietly(this.writer);
/*  275 */       this.writer = null;
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public void setWriter(Writer writer) {
/*  281 */     if (!(writer instanceof JsonWriter)) writer = new JsonWriter(writer); 
/*  282 */     this.writer = (JsonWriter)writer;
/*  283 */     this.writer.setOutputType(this.outputType);
/*  284 */     this.writer.setQuoteLongValues(this.quoteLongValues);
/*      */   }
/*      */   
/*      */   public JsonWriter getWriter() {
/*  288 */     return this.writer;
/*      */   }
/*      */ 
/*      */   
/*      */   public void writeFields(Object object) {
/*  293 */     Class<?> type = object.getClass();
/*      */     
/*  295 */     Object[] defaultValues = getDefaultValues(type);
/*      */     
/*  297 */     OrderedMap<String, FieldMetadata> fields = getFields(type);
/*  298 */     int defaultIndex = 0;
/*  299 */     Array<String> fieldNames = fields.orderedKeys();
/*  300 */     for (int i = 0, n = fieldNames.size; i < n; i++) {
/*  301 */       FieldMetadata metadata = fields.get(fieldNames.get(i));
/*  302 */       if (this.ignoreDeprecated && metadata.deprecated)
/*  303 */         continue;  Field field = metadata.field;
/*      */       try {
/*  305 */         Object value = field.get(object);
/*  306 */         if (defaultValues != null) {
/*  307 */           Object defaultValue = defaultValues[defaultIndex++];
/*  308 */           if (value == null && defaultValue == null)
/*  309 */             continue;  if (value != null && defaultValue != null) {
/*  310 */             if (value.equals(defaultValue))
/*  311 */               continue;  if (value.getClass().isArray() && defaultValue.getClass().isArray()) {
/*  312 */               this.equals1[0] = value;
/*  313 */               this.equals2[0] = defaultValue;
/*  314 */               if (Arrays.deepEquals(this.equals1, this.equals2)) {
/*      */                 continue;
/*      */               }
/*      */             } 
/*      */           } 
/*      */         } 
/*  320 */         this.writer.name(field.getName());
/*  321 */         writeValue(value, field.getType(), metadata.elementType);
/*  322 */       } catch (ReflectionException ex) {
/*  323 */         throw new SerializationException("Error accessing field: " + field.getName() + " (" + type.getName() + ")", ex);
/*  324 */       } catch (SerializationException ex) {
/*  325 */         ex.addTrace(field + " (" + type.getName() + ")");
/*  326 */         throw ex;
/*  327 */       } catch (Exception runtimeEx) {
/*  328 */         SerializationException ex = new SerializationException(runtimeEx);
/*  329 */         ex.addTrace(field + " (" + type.getName() + ")");
/*  330 */         throw ex;
/*      */       } 
/*      */       continue;
/*      */     }  } @Null
/*      */   private Object[] getDefaultValues(Class<?> type) {
/*      */     Object object;
/*  336 */     if (!this.usePrototypes) return null; 
/*  337 */     if (this.classToDefaultValues.containsKey(type)) return this.classToDefaultValues.<Class<?>>get(type);
/*      */     
/*      */     try {
/*  340 */       object = newInstance(type);
/*  341 */     } catch (Exception ex) {
/*  342 */       this.classToDefaultValues.put(type, null);
/*  343 */       return null;
/*      */     } 
/*      */     
/*  346 */     OrderedMap<String, FieldMetadata> fields = getFields(type);
/*  347 */     Object[] values = new Object[fields.size];
/*  348 */     this.classToDefaultValues.put(type, values);
/*      */     
/*  350 */     int defaultIndex = 0;
/*  351 */     Array<String> fieldNames = fields.orderedKeys();
/*  352 */     for (int i = 0, n = fieldNames.size; i < n; i++) {
/*  353 */       FieldMetadata metadata = fields.get(fieldNames.get(i));
/*  354 */       if (!this.ignoreDeprecated || !metadata.deprecated) {
/*  355 */         Field field = metadata.field;
/*      */         try {
/*  357 */           values[defaultIndex++] = field.get(object);
/*  358 */         } catch (ReflectionException ex) {
/*  359 */           throw new SerializationException("Error accessing field: " + field.getName() + " (" + type.getName() + ")", ex);
/*  360 */         } catch (SerializationException ex) {
/*  361 */           ex.addTrace(field + " (" + type.getName() + ")");
/*  362 */           throw ex;
/*  363 */         } catch (RuntimeException runtimeEx) {
/*  364 */           SerializationException ex = new SerializationException(runtimeEx);
/*  365 */           ex.addTrace(field + " (" + type.getName() + ")");
/*  366 */           throw ex;
/*      */         } 
/*      */       } 
/*  369 */     }  return values;
/*      */   }
/*      */ 
/*      */   
/*      */   public void writeField(Object object, String name) {
/*  374 */     writeField(object, name, name, null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeField(Object object, String name, @Null Class elementType) {
/*  380 */     writeField(object, name, name, elementType);
/*      */   }
/*      */ 
/*      */   
/*      */   public void writeField(Object object, String fieldName, String jsonName) {
/*  385 */     writeField(object, fieldName, jsonName, null);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeField(Object object, String fieldName, String jsonName, @Null Class elementType) {
/*  391 */     Class<?> type = object.getClass();
/*  392 */     FieldMetadata metadata = getFields(type).get(fieldName);
/*  393 */     if (metadata == null) throw new SerializationException("Field not found: " + fieldName + " (" + type.getName() + ")"); 
/*  394 */     Field field = metadata.field;
/*  395 */     if (elementType == null) elementType = metadata.elementType;
/*      */     
/*      */     try {
/*  398 */       this.writer.name(jsonName);
/*  399 */       writeValue(field.get(object), field.getType(), elementType);
/*  400 */     } catch (ReflectionException ex) {
/*  401 */       throw new SerializationException("Error accessing field: " + field.getName() + " (" + type.getName() + ")", ex);
/*  402 */     } catch (SerializationException ex) {
/*  403 */       ex.addTrace(field + " (" + type.getName() + ")");
/*  404 */       throw ex;
/*  405 */     } catch (Exception runtimeEx) {
/*  406 */       SerializationException ex = new SerializationException(runtimeEx);
/*  407 */       ex.addTrace(field + " (" + type.getName() + ")");
/*  408 */       throw ex;
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeValue(String name, @Null Object value) {
/*      */     try {
/*  417 */       this.writer.name(name);
/*  418 */     } catch (IOException ex) {
/*  419 */       throw new SerializationException(ex);
/*      */     } 
/*  421 */     if (value == null) {
/*  422 */       writeValue(value, (Class)null, (Class)null);
/*      */     } else {
/*  424 */       writeValue(value, value.getClass(), (Class)null);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeValue(String name, @Null Object value, @Null Class knownType) {
/*      */     try {
/*  434 */       this.writer.name(name);
/*  435 */     } catch (IOException ex) {
/*  436 */       throw new SerializationException(ex);
/*      */     } 
/*  438 */     writeValue(value, knownType, (Class)null);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeValue(String name, @Null Object value, @Null Class knownType, @Null Class elementType) {
/*      */     try {
/*  448 */       this.writer.name(name);
/*  449 */     } catch (IOException ex) {
/*  450 */       throw new SerializationException(ex);
/*      */     } 
/*  452 */     writeValue(value, knownType, elementType);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeValue(@Null Object value) {
/*  458 */     if (value == null) {
/*  459 */       writeValue(value, (Class)null, (Class)null);
/*      */     } else {
/*  461 */       writeValue(value, value.getClass(), (Class)null);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeValue(@Null Object value, @Null Class knownType) {
/*  468 */     writeValue(value, knownType, (Class)null); } public void writeValue(@Null Object value, @Null Class<String> knownType, @Null Class<?> elementType) { try {
/*      */       Class<ObjectMap> clazz8;
/*      */       Class<ObjectIntMap> clazz7;
/*      */       Class<ObjectFloatMap> clazz6;
/*      */       Class<ObjectSet> clazz5;
/*      */       Class<IntMap> clazz4;
/*      */       Class<LongMap> clazz3;
/*      */       Class<IntSet> clazz2;
/*      */       Class<ArrayMap> clazz1;
/*      */       Class<HashMap> clazz;
/*  478 */       if (value == null) {
/*  479 */         this.writer.value(null);
/*      */         
/*      */         return;
/*      */       } 
/*  483 */       if ((knownType != null && knownType.isPrimitive()) || knownType == String.class || knownType == Integer.class || knownType == Boolean.class || knownType == Float.class || knownType == Long.class || knownType == Double.class || knownType == Short.class || knownType == Byte.class || knownType == Character.class) {
/*      */ 
/*      */         
/*  486 */         this.writer.value(value);
/*      */         
/*      */         return;
/*      */       } 
/*  490 */       Class<?> actualType = value.getClass();
/*      */       
/*  492 */       if (actualType.isPrimitive() || actualType == String.class || actualType == Integer.class || actualType == Boolean.class || actualType == Float.class || actualType == Long.class || actualType == Double.class || actualType == Short.class || actualType == Byte.class || actualType == Character.class) {
/*      */ 
/*      */         
/*  495 */         writeObjectStart(actualType, null);
/*  496 */         writeValue("value", value);
/*  497 */         writeObjectEnd();
/*      */         
/*      */         return;
/*      */       } 
/*  501 */       if (value instanceof Serializable) {
/*  502 */         writeObjectStart(actualType, knownType);
/*  503 */         ((Serializable)value).write(this);
/*  504 */         writeObjectEnd();
/*      */         
/*      */         return;
/*      */       } 
/*  508 */       Serializer<Object> serializer = this.classToSerializer.<Class<?>>get(actualType);
/*  509 */       if (serializer != null) {
/*  510 */         serializer.write(this, value, knownType);
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  515 */       if (value instanceof Array) {
/*  516 */         if (knownType != null && actualType != knownType && actualType != Array.class) {
/*  517 */           throw new SerializationException("Serialization of an Array other than the known type is not supported.\nKnown type: " + knownType + "\nActual type: " + actualType);
/*      */         }
/*  519 */         writeArrayStart();
/*  520 */         Array array = (Array)value;
/*  521 */         for (int i = 0, n = array.size; i < n; i++)
/*  522 */           writeValue(array.get(i), elementType, (Class)null); 
/*  523 */         writeArrayEnd();
/*      */         return;
/*      */       } 
/*  526 */       if (value instanceof Queue) {
/*  527 */         if (knownType != null && actualType != knownType && actualType != Queue.class) {
/*  528 */           throw new SerializationException("Serialization of a Queue other than the known type is not supported.\nKnown type: " + knownType + "\nActual type: " + actualType);
/*      */         }
/*  530 */         writeArrayStart();
/*  531 */         Queue queue = (Queue)value;
/*  532 */         for (int i = 0, n = queue.size; i < n; i++)
/*  533 */           writeValue(queue.get(i), elementType, (Class)null); 
/*  534 */         writeArrayEnd();
/*      */         return;
/*      */       } 
/*  537 */       if (value instanceof Collection) {
/*  538 */         if (this.typeName != null && actualType != ArrayList.class && (knownType == null || knownType != actualType)) {
/*  539 */           writeObjectStart(actualType, knownType);
/*  540 */           writeArrayStart("items");
/*  541 */           for (Object item : value)
/*  542 */             writeValue(item, elementType, (Class)null); 
/*  543 */           writeArrayEnd();
/*  544 */           writeObjectEnd();
/*      */         } else {
/*  546 */           writeArrayStart();
/*  547 */           for (Object item : value)
/*  548 */             writeValue(item, elementType, (Class)null); 
/*  549 */           writeArrayEnd();
/*      */         } 
/*      */         return;
/*      */       } 
/*  553 */       if (actualType.isArray()) {
/*  554 */         if (elementType == null) elementType = actualType.getComponentType(); 
/*  555 */         int length = ArrayReflection.getLength(value);
/*  556 */         writeArrayStart();
/*  557 */         for (int i = 0; i < length; i++)
/*  558 */           writeValue(ArrayReflection.get(value, i), elementType, (Class)null); 
/*  559 */         writeArrayEnd();
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  564 */       if (value instanceof ObjectMap) {
/*  565 */         if (knownType == null) clazz8 = ObjectMap.class; 
/*  566 */         writeObjectStart(actualType, clazz8);
/*  567 */         for (ObjectMap.Entries<ObjectMap.Entry> entries = ((ObjectMap)value).entries().iterator(); entries.hasNext(); ) { ObjectMap.Entry entry = entries.next();
/*  568 */           this.writer.name(convertToString(entry.key));
/*  569 */           writeValue(entry.value, elementType, (Class)null); }
/*      */         
/*  571 */         writeObjectEnd();
/*      */         return;
/*      */       } 
/*  574 */       if (value instanceof ObjectIntMap) {
/*  575 */         if (clazz8 == null) clazz7 = ObjectIntMap.class; 
/*  576 */         writeObjectStart(actualType, clazz7);
/*  577 */         for (ObjectIntMap.Entries<ObjectIntMap.Entry> entries = ((ObjectIntMap)value).entries().iterator(); entries.hasNext(); ) { ObjectIntMap.Entry entry = entries.next();
/*  578 */           this.writer.name(convertToString(entry.key));
/*  579 */           writeValue(Integer.valueOf(entry.value), Integer.class); }
/*      */         
/*  581 */         writeObjectEnd();
/*      */         return;
/*      */       } 
/*  584 */       if (value instanceof ObjectFloatMap) {
/*  585 */         if (clazz7 == null) clazz6 = ObjectFloatMap.class; 
/*  586 */         writeObjectStart(actualType, clazz6);
/*  587 */         for (ObjectFloatMap.Entries<ObjectFloatMap.Entry> entries = ((ObjectFloatMap)value).entries().iterator(); entries.hasNext(); ) { ObjectFloatMap.Entry entry = entries.next();
/*  588 */           this.writer.name(convertToString(entry.key));
/*  589 */           writeValue(Float.valueOf(entry.value), Float.class); }
/*      */         
/*  591 */         writeObjectEnd();
/*      */         return;
/*      */       } 
/*  594 */       if (value instanceof ObjectSet) {
/*  595 */         if (clazz6 == null) clazz5 = ObjectSet.class; 
/*  596 */         writeObjectStart(actualType, clazz5);
/*  597 */         this.writer.name("values");
/*  598 */         writeArrayStart();
/*  599 */         for (ObjectSet.ObjectSetIterator objectSetIterator = ((ObjectSet)value).iterator(); objectSetIterator.hasNext(); ) { Object entry = objectSetIterator.next();
/*  600 */           writeValue(entry, elementType, (Class)null); }
/*  601 */          writeArrayEnd();
/*  602 */         writeObjectEnd();
/*      */         return;
/*      */       } 
/*  605 */       if (value instanceof IntMap) {
/*  606 */         if (clazz5 == null) clazz4 = IntMap.class; 
/*  607 */         writeObjectStart(actualType, clazz4);
/*  608 */         for (IntMap.Entry entry : ((IntMap)value).entries()) {
/*  609 */           this.writer.name(String.valueOf(entry.key));
/*  610 */           writeValue(entry.value, elementType, (Class)null);
/*      */         } 
/*  612 */         writeObjectEnd();
/*      */         return;
/*      */       } 
/*  615 */       if (value instanceof LongMap) {
/*  616 */         if (clazz4 == null) clazz3 = LongMap.class; 
/*  617 */         writeObjectStart(actualType, clazz3);
/*  618 */         for (LongMap.Entry entry : ((LongMap)value).entries()) {
/*  619 */           this.writer.name(String.valueOf(entry.key));
/*  620 */           writeValue(entry.value, elementType, (Class)null);
/*      */         } 
/*  622 */         writeObjectEnd();
/*      */         return;
/*      */       } 
/*  625 */       if (value instanceof IntSet) {
/*  626 */         if (clazz3 == null) clazz2 = IntSet.class; 
/*  627 */         writeObjectStart(actualType, clazz2);
/*  628 */         this.writer.name("values");
/*  629 */         writeArrayStart();
/*  630 */         for (IntSet.IntSetIterator iter = ((IntSet)value).iterator(); iter.hasNext;)
/*  631 */           writeValue(Integer.valueOf(iter.next()), Integer.class, (Class)null); 
/*  632 */         writeArrayEnd();
/*  633 */         writeObjectEnd();
/*      */         return;
/*      */       } 
/*  636 */       if (value instanceof ArrayMap) {
/*  637 */         if (clazz2 == null) clazz1 = ArrayMap.class; 
/*  638 */         writeObjectStart(actualType, clazz1);
/*  639 */         ArrayMap map = (ArrayMap)value;
/*  640 */         for (int i = 0, n = map.size; i < n; i++) {
/*  641 */           this.writer.name(convertToString(map.keys[i]));
/*  642 */           writeValue(map.values[i], elementType, (Class)null);
/*      */         } 
/*  644 */         writeObjectEnd();
/*      */         return;
/*      */       } 
/*  647 */       if (value instanceof Map) {
/*  648 */         if (clazz1 == null) clazz = HashMap.class; 
/*  649 */         writeObjectStart(actualType, clazz);
/*  650 */         for (Map.Entry entry : ((Map)value).entrySet()) {
/*  651 */           this.writer.name(convertToString(entry.getKey()));
/*  652 */           writeValue(entry.getValue(), elementType, (Class)null);
/*      */         } 
/*  654 */         writeObjectEnd();
/*      */         
/*      */         return;
/*      */       } 
/*      */       
/*  659 */       if (ClassReflection.isAssignableFrom(Enum.class, actualType)) {
/*  660 */         if (this.typeName != null && (clazz == null || clazz != actualType)) {
/*      */           
/*  662 */           if (actualType.getEnumConstants() == null) actualType = actualType.getSuperclass();
/*      */           
/*  664 */           writeObjectStart(actualType, null);
/*  665 */           this.writer.name("value");
/*  666 */           this.writer.value(convertToString((Enum)value));
/*  667 */           writeObjectEnd();
/*      */         } else {
/*  669 */           this.writer.value(convertToString((Enum)value));
/*      */         } 
/*      */         
/*      */         return;
/*      */       } 
/*  674 */       writeObjectStart(actualType, clazz);
/*  675 */       writeFields(value);
/*  676 */       writeObjectEnd();
/*  677 */     } catch (IOException ex) {
/*  678 */       throw new SerializationException(ex);
/*      */     }  }
/*      */ 
/*      */   
/*      */   public void writeObjectStart(String name) {
/*      */     try {
/*  684 */       this.writer.name(name);
/*  685 */     } catch (IOException ex) {
/*  686 */       throw new SerializationException(ex);
/*      */     } 
/*  688 */     writeObjectStart();
/*      */   }
/*      */ 
/*      */   
/*      */   public void writeObjectStart(String name, Class actualType, @Null Class knownType) {
/*      */     try {
/*  694 */       this.writer.name(name);
/*  695 */     } catch (IOException ex) {
/*  696 */       throw new SerializationException(ex);
/*      */     } 
/*  698 */     writeObjectStart(actualType, knownType);
/*      */   }
/*      */   
/*      */   public void writeObjectStart() {
/*      */     try {
/*  703 */       this.writer.object();
/*  704 */     } catch (IOException ex) {
/*  705 */       throw new SerializationException(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void writeObjectStart(Class actualType, @Null Class knownType) {
/*      */     try {
/*  713 */       this.writer.object();
/*  714 */     } catch (IOException ex) {
/*  715 */       throw new SerializationException(ex);
/*      */     } 
/*  717 */     if (knownType == null || knownType != actualType) writeType(actualType); 
/*      */   }
/*      */   
/*      */   public void writeObjectEnd() {
/*      */     try {
/*  722 */       this.writer.pop();
/*  723 */     } catch (IOException ex) {
/*  724 */       throw new SerializationException(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void writeArrayStart(String name) {
/*      */     try {
/*  730 */       this.writer.name(name);
/*  731 */       this.writer.array();
/*  732 */     } catch (IOException ex) {
/*  733 */       throw new SerializationException(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void writeArrayStart() {
/*      */     try {
/*  739 */       this.writer.array();
/*  740 */     } catch (IOException ex) {
/*  741 */       throw new SerializationException(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void writeArrayEnd() {
/*      */     try {
/*  747 */       this.writer.pop();
/*  748 */     } catch (IOException ex) {
/*  749 */       throw new SerializationException(ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public void writeType(Class type) {
/*  754 */     if (this.typeName == null)
/*  755 */       return;  String className = getTag(type);
/*  756 */     if (className == null) className = type.getName(); 
/*      */     try {
/*  758 */       this.writer.set(this.typeName, className);
/*  759 */     } catch (IOException ex) {
/*  760 */       throw new SerializationException(ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, Reader reader) {
/*  768 */     return readValue(type, (Class)null, (new JsonReader()).parse(reader));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, Class elementType, Reader reader) {
/*  775 */     return readValue(type, elementType, (new JsonReader()).parse(reader));
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, InputStream input) {
/*  781 */     return readValue(type, (Class)null, (new JsonReader()).parse(input));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, Class elementType, InputStream input) {
/*  788 */     return readValue(type, elementType, (new JsonReader()).parse(input));
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, FileHandle file) {
/*      */     try {
/*  795 */       return readValue(type, (Class)null, (new JsonReader()).parse(file));
/*  796 */     } catch (Exception ex) {
/*  797 */       throw new SerializationException("Error reading file: " + file, ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, Class elementType, FileHandle file) {
/*      */     try {
/*  806 */       return readValue(type, elementType, (new JsonReader()).parse(file));
/*  807 */     } catch (Exception ex) {
/*  808 */       throw new SerializationException("Error reading file: " + file, ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, char[] data, int offset, int length) {
/*  815 */     return readValue(type, (Class)null, (new JsonReader()).parse(data, offset, length));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, Class elementType, char[] data, int offset, int length) {
/*  822 */     return readValue(type, elementType, (new JsonReader()).parse(data, offset, length));
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, String json) {
/*  828 */     return readValue(type, (Class)null, (new JsonReader()).parse(json));
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T fromJson(Class<T> type, Class elementType, String json) {
/*  834 */     return readValue(type, elementType, (new JsonReader()).parse(json));
/*      */   }
/*      */   
/*      */   public void readField(Object object, String name, JsonValue jsonData) {
/*  838 */     readField(object, name, name, (Class)null, jsonData);
/*      */   }
/*      */   
/*      */   public void readField(Object object, String name, @Null Class elementType, JsonValue jsonData) {
/*  842 */     readField(object, name, name, elementType, jsonData);
/*      */   }
/*      */   
/*      */   public void readField(Object object, String fieldName, String jsonName, JsonValue jsonData) {
/*  846 */     readField(object, fieldName, jsonName, (Class)null, jsonData);
/*      */   }
/*      */ 
/*      */   
/*      */   public void readField(Object object, String fieldName, String jsonName, @Null Class elementType, JsonValue jsonMap) {
/*  851 */     Class<?> type = object.getClass();
/*  852 */     FieldMetadata metadata = getFields(type).get(fieldName);
/*  853 */     if (metadata == null) throw new SerializationException("Field not found: " + fieldName + " (" + type.getName() + ")"); 
/*  854 */     Field field = metadata.field;
/*  855 */     if (elementType == null) elementType = metadata.elementType; 
/*  856 */     readField(object, field, jsonName, elementType, jsonMap);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void readField(@Null Object object, Field field, String jsonName, @Null Class elementType, JsonValue jsonMap) {
/*  862 */     JsonValue jsonValue = jsonMap.get(jsonName);
/*  863 */     if (jsonValue == null)
/*      */       return;  try {
/*  865 */       field.set(object, readValue(field.getType(), elementType, jsonValue));
/*  866 */     } catch (ReflectionException ex) {
/*  867 */       throw new SerializationException("Error accessing field: " + field
/*  868 */           .getName() + " (" + field.getDeclaringClass().getName() + ")", ex);
/*  869 */     } catch (SerializationException ex) {
/*  870 */       ex.addTrace(field.getName() + " (" + field.getDeclaringClass().getName() + ")");
/*  871 */       throw ex;
/*  872 */     } catch (RuntimeException runtimeEx) {
/*  873 */       SerializationException ex = new SerializationException(runtimeEx);
/*  874 */       ex.addTrace(jsonValue.trace());
/*  875 */       ex.addTrace(field.getName() + " (" + field.getDeclaringClass().getName() + ")");
/*  876 */       throw ex;
/*      */     } 
/*      */   }
/*      */   
/*      */   public void readFields(Object object, JsonValue jsonMap) {
/*  881 */     Class<?> type = object.getClass();
/*  882 */     OrderedMap<String, FieldMetadata> fields = getFields(type);
/*  883 */     for (JsonValue child = jsonMap.child; child != null; child = child.next) {
/*  884 */       FieldMetadata metadata = fields.get(child.name().replace(" ", "_"));
/*  885 */       if (metadata == null) {
/*  886 */         if (!child.name.equals(this.typeName) && 
/*  887 */           !this.ignoreUnknownFields && !ignoreUnknownField(type, child.name))
/*      */         {
/*      */ 
/*      */ 
/*      */           
/*  892 */           SerializationException ex = new SerializationException("Field not found: " + child.name + " (" + type.getName() + ")");
/*  893 */           ex.addTrace(child.trace());
/*  894 */           throw ex;
/*      */         }
/*      */       
/*  897 */       } else if (!this.ignoreDeprecated || this.readDeprecated || !metadata.deprecated) {
/*      */         
/*  899 */         Field field = metadata.field;
/*      */         try {
/*  901 */           field.set(object, readValue(field.getType(), metadata.elementType, child));
/*  902 */         } catch (ReflectionException ex) {
/*  903 */           throw new SerializationException("Error accessing field: " + field.getName() + " (" + type.getName() + ")", ex);
/*  904 */         } catch (SerializationException ex) {
/*  905 */           ex.addTrace(field.getName() + " (" + type.getName() + ")");
/*  906 */           throw ex;
/*  907 */         } catch (RuntimeException runtimeEx) {
/*  908 */           SerializationException ex = new SerializationException(runtimeEx);
/*  909 */           ex.addTrace(child.trace());
/*  910 */           ex.addTrace(field.getName() + " (" + type.getName() + ")");
/*  911 */           throw ex;
/*      */         } 
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   protected boolean ignoreUnknownField(Class type, String fieldName) {
/*  923 */     return false;
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T readValue(String name, @Null Class<T> type, JsonValue jsonMap) {
/*  929 */     return readValue(type, (Class)null, jsonMap.get(name));
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T readValue(String name, @Null Class<T> type, T defaultValue, JsonValue jsonMap) {
/*  935 */     JsonValue jsonValue = jsonMap.get(name);
/*  936 */     if (jsonValue == null) return defaultValue; 
/*  937 */     return readValue(type, (Class)null, jsonValue);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T readValue(String name, @Null Class<T> type, @Null Class elementType, JsonValue jsonMap) {
/*  944 */     return readValue(type, elementType, jsonMap.get(name));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T readValue(String name, @Null Class<T> type, @Null Class elementType, T defaultValue, JsonValue jsonMap) {
/*  951 */     JsonValue jsonValue = jsonMap.get(name);
/*  952 */     return readValue(type, elementType, defaultValue, jsonValue);
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T readValue(@Null Class<T> type, @Null Class elementType, T defaultValue, JsonValue jsonData) {
/*  959 */     if (jsonData == null) return defaultValue; 
/*  960 */     return readValue(type, elementType, jsonData);
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T readValue(@Null Class<T> type, JsonValue jsonData) {
/*  966 */     return readValue(type, (Class)null, jsonData);
/*      */   }
/*      */ 
/*      */   
/*      */   @Null
/*      */   public <T> T readValue(@Null Class<T> type, @Null Class<?> elementType, JsonValue jsonData) {
/*      */     Class<Array> clazz;
/*  973 */     if (jsonData == null) return null;
/*      */     
/*  975 */     if (jsonData.isObject()) {
/*  976 */       String className = (this.typeName == null) ? null : jsonData.getString(this.typeName, null);
/*  977 */       if (className != null) {
/*  978 */         type = getClass(className);
/*  979 */         if (type == null) {
/*      */           try {
/*  981 */             type = ClassReflection.forName(className);
/*  982 */           } catch (ReflectionException ex) {
/*  983 */             throw new SerializationException(ex);
/*      */           } 
/*      */         }
/*      */       } 
/*      */       
/*  988 */       if (type == null) {
/*  989 */         if (this.defaultSerializer != null) return this.defaultSerializer.read(this, jsonData, type); 
/*  990 */         return (T)jsonData;
/*      */       } 
/*      */       
/*  993 */       if (this.typeName != null && ClassReflection.isAssignableFrom(Collection.class, type)) {
/*      */         
/*  995 */         jsonData = jsonData.get("items");
/*  996 */         if (jsonData == null) throw new SerializationException("Unable to convert object to collection: " + jsonData + " (" + type
/*  997 */               .getName() + ")"); 
/*      */       } else {
/*  999 */         Serializer<T> serializer = this.classToSerializer.<Class<T>>get(type);
/* 1000 */         if (serializer != null) return serializer.read(this, jsonData, type);
/*      */         
/* 1002 */         if (type == String.class || type == Integer.class || type == Boolean.class || type == Float.class || type == Long.class || type == Double.class || type == Short.class || type == Byte.class || type == Character.class || 
/*      */           
/* 1004 */           ClassReflection.isAssignableFrom(Enum.class, type)) {
/* 1005 */           return readValue("value", type, jsonData);
/*      */         }
/*      */         
/* 1008 */         Object object = newInstance(type);
/*      */         
/* 1010 */         if (object instanceof Serializable) {
/* 1011 */           ((Serializable)object).read(this, jsonData);
/* 1012 */           return (T)object;
/*      */         } 
/*      */ 
/*      */         
/* 1016 */         if (object instanceof ObjectMap) {
/* 1017 */           ObjectMap result = (ObjectMap)object;
/* 1018 */           for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1019 */             result.put(child.name, readValue(elementType, (Class)null, child)); 
/* 1020 */           return (T)result;
/*      */         } 
/* 1022 */         if (object instanceof ObjectIntMap) {
/* 1023 */           ObjectIntMap<String> result = (ObjectIntMap)object;
/* 1024 */           for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1025 */             result.put(child.name, ((Integer)readValue(Integer.class, (Class)null, child)).intValue()); 
/* 1026 */           return (T)result;
/*      */         } 
/* 1028 */         if (object instanceof ObjectFloatMap) {
/* 1029 */           ObjectFloatMap<String> result = (ObjectFloatMap)object;
/* 1030 */           for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1031 */             result.put(child.name, ((Float)readValue(Float.class, (Class)null, child)).floatValue()); 
/* 1032 */           return (T)result;
/*      */         } 
/* 1034 */         if (object instanceof ObjectSet) {
/* 1035 */           ObjectSet result = (ObjectSet)object;
/* 1036 */           for (JsonValue child = jsonData.getChild("values"); child != null; child = child.next)
/* 1037 */             result.add(readValue(elementType, (Class)null, child)); 
/* 1038 */           return (T)result;
/*      */         } 
/* 1040 */         if (object instanceof IntMap) {
/* 1041 */           IntMap result = (IntMap)object;
/* 1042 */           for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1043 */             result.put(Integer.parseInt(child.name), readValue(elementType, (Class)null, child)); 
/* 1044 */           return (T)result;
/*      */         } 
/* 1046 */         if (object instanceof LongMap) {
/* 1047 */           LongMap result = (LongMap)object;
/* 1048 */           for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1049 */             result.put(Long.parseLong(child.name), readValue(elementType, (Class)null, child)); 
/* 1050 */           return (T)result;
/*      */         } 
/* 1052 */         if (object instanceof IntSet) {
/* 1053 */           IntSet result = (IntSet)object;
/* 1054 */           for (JsonValue child = jsonData.getChild("values"); child != null; child = child.next)
/* 1055 */             result.add(child.asInt()); 
/* 1056 */           return (T)result;
/*      */         } 
/* 1058 */         if (object instanceof ArrayMap) {
/* 1059 */           ArrayMap result = (ArrayMap)object;
/* 1060 */           for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1061 */             result.put(child.name, readValue(elementType, (Class)null, child)); 
/* 1062 */           return (T)result;
/*      */         } 
/* 1064 */         if (object instanceof Map) {
/* 1065 */           Map result = (Map)object;
/* 1066 */           for (JsonValue child = jsonData.child; child != null; child = child.next) {
/* 1067 */             if (!child.name.equals(this.typeName))
/* 1068 */               result.put(child.name, readValue(elementType, (Class)null, child)); 
/*      */           } 
/* 1070 */           return (T)result;
/*      */         } 
/*      */         
/* 1073 */         readFields(object, jsonData);
/* 1074 */         return (T)object;
/*      */       } 
/*      */     } 
/*      */     
/* 1078 */     if (type != null) {
/* 1079 */       Serializer<T> serializer = this.classToSerializer.<Class<T>>get(type);
/* 1080 */       if (serializer != null) return serializer.read(this, jsonData, type);
/*      */       
/* 1082 */       if (ClassReflection.isAssignableFrom(Serializable.class, type)) {
/*      */         
/* 1084 */         Object object = newInstance(type);
/* 1085 */         ((Serializable)object).read(this, jsonData);
/* 1086 */         return (T)object;
/*      */       } 
/*      */     } 
/*      */     
/* 1090 */     if (jsonData.isArray()) {
/*      */       
/* 1092 */       if (type == null || type == Object.class) clazz = Array.class; 
/* 1093 */       if (ClassReflection.isAssignableFrom(Array.class, clazz)) {
/* 1094 */         Array result = (clazz == Array.class) ? new Array() : (Array)newInstance(clazz);
/* 1095 */         for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1096 */           result.add(readValue(elementType, (Class)null, child)); 
/* 1097 */         return (T)result;
/*      */       } 
/* 1099 */       if (ClassReflection.isAssignableFrom(Queue.class, clazz)) {
/* 1100 */         Queue result = (clazz == Queue.class) ? new Queue() : (Queue)newInstance(clazz);
/* 1101 */         for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1102 */           result.addLast(readValue(elementType, (Class)null, child)); 
/* 1103 */         return (T)result;
/*      */       } 
/* 1105 */       if (ClassReflection.isAssignableFrom(Collection.class, clazz)) {
/* 1106 */         Collection result = clazz.isInterface() ? new ArrayList() : (Collection)newInstance(clazz);
/* 1107 */         for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1108 */           result.add(readValue(elementType, (Class)null, child)); 
/* 1109 */         return (T)result;
/*      */       } 
/* 1111 */       if (clazz.isArray()) {
/* 1112 */         Class<?> componentType = clazz.getComponentType();
/* 1113 */         if (elementType == null) elementType = componentType; 
/* 1114 */         Object result = ArrayReflection.newInstance(componentType, jsonData.size);
/* 1115 */         int i = 0;
/* 1116 */         for (JsonValue child = jsonData.child; child != null; child = child.next)
/* 1117 */           ArrayReflection.set(result, i++, readValue(elementType, (Class)null, child)); 
/* 1118 */         return (T)result;
/*      */       } 
/* 1120 */       throw new SerializationException("Unable to convert value to required type: " + jsonData + " (" + clazz.getName() + ")");
/*      */     } 
/*      */     
/* 1123 */     if (jsonData.isNumber()) {
/*      */       try {
/* 1125 */         if (clazz == null || clazz == float.class || clazz == Float.class) return (T)Float.valueOf(jsonData.asFloat()); 
/* 1126 */         if (clazz == int.class || clazz == Integer.class) return (T)Integer.valueOf(jsonData.asInt()); 
/* 1127 */         if (clazz == long.class || clazz == Long.class) return (T)Long.valueOf(jsonData.asLong()); 
/* 1128 */         if (clazz == double.class || clazz == Double.class) return (T)Double.valueOf(jsonData.asDouble()); 
/* 1129 */         if (clazz == String.class) return (T)jsonData.asString(); 
/* 1130 */         if (clazz == short.class || clazz == Short.class) return (T)Short.valueOf(jsonData.asShort()); 
/* 1131 */         if (clazz == byte.class || clazz == Byte.class) return (T)Byte.valueOf(jsonData.asByte()); 
/* 1132 */       } catch (NumberFormatException numberFormatException) {}
/*      */       
/* 1134 */       jsonData = new JsonValue(jsonData.asString());
/*      */     } 
/*      */     
/* 1137 */     if (jsonData.isBoolean()) {
/*      */       try {
/* 1139 */         if (clazz == null || clazz == boolean.class || clazz == Boolean.class) return (T)Boolean.valueOf(jsonData.asBoolean()); 
/* 1140 */       } catch (NumberFormatException numberFormatException) {}
/*      */       
/* 1142 */       jsonData = new JsonValue(jsonData.asString());
/*      */     } 
/*      */     
/* 1145 */     if (jsonData.isString()) {
/* 1146 */       String string = jsonData.asString();
/* 1147 */       if (clazz == null || clazz == String.class) return (T)string; 
/*      */       try {
/* 1149 */         if (clazz == int.class || clazz == Integer.class) return (T)Integer.valueOf(string); 
/* 1150 */         if (clazz == float.class || clazz == Float.class) return (T)Float.valueOf(string); 
/* 1151 */         if (clazz == long.class || clazz == Long.class) return (T)Long.valueOf(string); 
/* 1152 */         if (clazz == double.class || clazz == Double.class) return (T)Double.valueOf(string); 
/* 1153 */         if (clazz == short.class || clazz == Short.class) return (T)Short.valueOf(string); 
/* 1154 */         if (clazz == byte.class || clazz == Byte.class) return (T)Byte.valueOf(string); 
/* 1155 */       } catch (NumberFormatException numberFormatException) {}
/*      */       
/* 1157 */       if (clazz == boolean.class || clazz == Boolean.class) return (T)Boolean.valueOf(string); 
/* 1158 */       if (clazz == char.class || clazz == Character.class) return (T)Character.valueOf(string.charAt(0)); 
/* 1159 */       if (ClassReflection.isAssignableFrom(Enum.class, clazz)) {
/* 1160 */         Enum[] constants = (Enum[])clazz.getEnumConstants();
/* 1161 */         for (int i = 0, n = constants.length; i < n; i++) {
/* 1162 */           Enum e = constants[i];
/* 1163 */           if (string.equals(convertToString(e))) return (T)e; 
/*      */         } 
/*      */       } 
/* 1166 */       if (clazz == CharSequence.class) return (T)string; 
/* 1167 */       throw new SerializationException("Unable to convert value to required type: " + jsonData + " (" + clazz.getName() + ")");
/*      */     } 
/*      */     
/* 1170 */     return null;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void copyFields(Object from, Object to) {
/* 1177 */     OrderedMap<String, FieldMetadata> toFields = getFields(to.getClass());
/* 1178 */     for (ObjectMap.Entries<String, FieldMetadata> entries = getFields(from.getClass()).iterator(); entries.hasNext(); ) { ObjectMap.Entry<String, FieldMetadata> entry = (ObjectMap.Entry<String, FieldMetadata>)entries.next();
/* 1179 */       FieldMetadata toField = toFields.get(entry.key);
/* 1180 */       Field fromField = ((FieldMetadata)entry.value).field;
/* 1181 */       if (toField == null) throw new SerializationException("To object is missing field: " + (String)entry.key); 
/*      */       try {
/* 1183 */         toField.field.set(to, fromField.get(from));
/* 1184 */       } catch (ReflectionException ex) {
/* 1185 */         throw new SerializationException("Error copying field: " + fromField.getName(), ex);
/*      */       }  }
/*      */   
/*      */   }
/*      */   
/*      */   private String convertToString(Enum e) {
/* 1191 */     return this.enumNames ? e.name() : e.toString();
/*      */   }
/*      */   
/*      */   private String convertToString(Object object) {
/* 1195 */     if (object instanceof Enum) return convertToString((Enum)object); 
/* 1196 */     if (object instanceof Class) return ((Class)object).getName(); 
/* 1197 */     return String.valueOf(object);
/*      */   }
/*      */   
/*      */   protected Object newInstance(Class type) {
/*      */     try {
/* 1202 */       return ClassReflection.newInstance(type);
/* 1203 */     } catch (Exception ex) {
/*      */ 
/*      */       
/* 1206 */       try { Constructor constructor = ClassReflection.getDeclaredConstructor(type, new Class[0]);
/* 1207 */         constructor.setAccessible(true);
/* 1208 */         return constructor.newInstance(new Object[0]); }
/* 1209 */       catch (SecurityException securityException) {  }
/* 1210 */       catch (ReflectionException ignored)
/* 1211 */       { if (ClassReflection.isAssignableFrom(Enum.class, type)) {
/* 1212 */           if (type.getEnumConstants() == null) type = type.getSuperclass(); 
/* 1213 */           return type.getEnumConstants()[0];
/*      */         } 
/* 1215 */         if (type.isArray())
/* 1216 */           throw new SerializationException("Encountered JSON object when expected array of type: " + type.getName(), ex); 
/* 1217 */         if (ClassReflection.isMemberClass(type) && !ClassReflection.isStaticClass(type)) {
/* 1218 */           throw new SerializationException("Class cannot be created (non-static member class): " + type.getName(), ex);
/*      */         }
/* 1220 */         throw new SerializationException("Class cannot be created (missing no-arg constructor): " + type.getName(), ex); }
/* 1221 */       catch (Exception privateConstructorException)
/* 1222 */       { ex = privateConstructorException; }
/*      */       
/* 1224 */       throw new SerializationException("Error constructing instance of class: " + type.getName(), ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public String prettyPrint(@Null Object object) {
/* 1229 */     return prettyPrint(object, 0);
/*      */   }
/*      */   
/*      */   public String prettyPrint(String json) {
/* 1233 */     return prettyPrint(json, 0);
/*      */   }
/*      */   
/*      */   public String prettyPrint(@Null Object object, int singleLineColumns) {
/* 1237 */     return prettyPrint(toJson(object), singleLineColumns);
/*      */   }
/*      */   
/*      */   public String prettyPrint(String json, int singleLineColumns) {
/* 1241 */     return (new JsonReader()).parse(json).prettyPrint(this.outputType, singleLineColumns);
/*      */   }
/*      */   
/*      */   public String prettyPrint(@Null Object object, JsonValue.PrettyPrintSettings settings) {
/* 1245 */     return prettyPrint(toJson(object), settings);
/*      */   }
/*      */   
/*      */   public String prettyPrint(String json, JsonValue.PrettyPrintSettings settings) {
/* 1249 */     return (new JsonReader()).parse(json).prettyPrint(settings);
/*      */   }
/*      */   
/*      */   private static class FieldMetadata {
/*      */     final Field field;
/*      */     Class elementType;
/*      */     boolean deprecated;
/*      */     
/*      */     public FieldMetadata(Field field) {
/* 1258 */       this.field = field;
/*      */       
/* 1260 */       int index = (ClassReflection.isAssignableFrom(ObjectMap.class, field.getType()) || ClassReflection.isAssignableFrom(Map.class, field.getType())) ? 1 : 0;
/* 1261 */       this.elementType = field.getElementType(index);
/* 1262 */       this.deprecated = field.isAnnotationPresent(Deprecated.class);
/*      */     }
/*      */   }
/*      */   
/*      */   public static interface Serializer<T> {
/*      */     void write(Json param1Json, T param1T, Class param1Class);
/*      */     
/*      */     T read(Json param1Json, JsonValue param1JsonValue, Class param1Class);
/*      */   }
/*      */   
/*      */   public static abstract class ReadOnlySerializer<T> implements Serializer<T> {
/*      */     public void write(Json json, T object, Class knownType) {}
/*      */     
/*      */     public abstract T read(Json param1Json, JsonValue param1JsonValue, Class param1Class);
/*      */   }
/*      */   
/*      */   public static interface Serializable {
/*      */     void write(Json param1Json);
/*      */     
/*      */     void read(Json param1Json, JsonValue param1JsonValue);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\Json.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */