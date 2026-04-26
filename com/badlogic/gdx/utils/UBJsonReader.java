/*     */ package com.badlogic.gdx.utils;
/*     */ 
/*     */ import com.badlogic.gdx.files.FileHandle;
/*     */ import java.io.DataInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UBJsonReader
/*     */   implements BaseJsonReader
/*     */ {
/*     */   public boolean oldFormat = true;
/*     */   
/*     */   public JsonValue parse(InputStream input) {
/*  36 */     DataInputStream din = null;
/*     */     try {
/*  38 */       din = new DataInputStream(input);
/*  39 */       return parse(din);
/*  40 */     } catch (IOException ex) {
/*  41 */       throw new SerializationException(ex);
/*     */     } finally {
/*  43 */       StreamUtils.closeQuietly(din);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public JsonValue parse(FileHandle file) {
/*     */     try {
/*  50 */       return parse(file.read(8192));
/*  51 */     } catch (Exception ex) {
/*  52 */       throw new SerializationException("Error parsing file: " + file, ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public JsonValue parse(DataInputStream din) throws IOException {
/*     */     try {
/*  58 */       return parse(din, din.readByte());
/*     */     } finally {
/*  60 */       StreamUtils.closeQuietly(din);
/*     */     } 
/*     */   }
/*     */   
/*     */   protected JsonValue parse(DataInputStream din, byte type) throws IOException {
/*  65 */     if (type == 91)
/*  66 */       return parseArray(din); 
/*  67 */     if (type == 123)
/*  68 */       return parseObject(din); 
/*  69 */     if (type == 90)
/*  70 */       return new JsonValue(JsonValue.ValueType.nullValue); 
/*  71 */     if (type == 84)
/*  72 */       return new JsonValue(true); 
/*  73 */     if (type == 70)
/*  74 */       return new JsonValue(false); 
/*  75 */     if (type == 66)
/*  76 */       return new JsonValue(readUChar(din)); 
/*  77 */     if (type == 85)
/*  78 */       return new JsonValue(readUChar(din)); 
/*  79 */     if (type == 105)
/*  80 */       return new JsonValue(this.oldFormat ? din.readShort() : din.readByte()); 
/*  81 */     if (type == 73)
/*  82 */       return new JsonValue(this.oldFormat ? din.readInt() : din.readShort()); 
/*  83 */     if (type == 108)
/*  84 */       return new JsonValue(din.readInt()); 
/*  85 */     if (type == 76)
/*  86 */       return new JsonValue(din.readLong()); 
/*  87 */     if (type == 100)
/*  88 */       return new JsonValue(din.readFloat()); 
/*  89 */     if (type == 68)
/*  90 */       return new JsonValue(din.readDouble()); 
/*  91 */     if (type == 115 || type == 83)
/*  92 */       return new JsonValue(parseString(din, type)); 
/*  93 */     if (type == 97 || type == 65)
/*  94 */       return parseData(din, type); 
/*  95 */     if (type == 67) {
/*  96 */       return new JsonValue(din.readChar());
/*     */     }
/*  98 */     throw new GdxRuntimeException("Unrecognized data type");
/*     */   }
/*     */   
/*     */   protected JsonValue parseArray(DataInputStream din) throws IOException {
/* 102 */     JsonValue result = new JsonValue(JsonValue.ValueType.array);
/* 103 */     byte type = din.readByte();
/* 104 */     byte valueType = 0;
/* 105 */     if (type == 36) {
/* 106 */       valueType = din.readByte();
/* 107 */       type = din.readByte();
/*     */     } 
/* 109 */     long size = -1L;
/* 110 */     if (type == 35) {
/* 111 */       size = parseSize(din, false, -1L);
/* 112 */       if (size < 0L) throw new GdxRuntimeException("Unrecognized data type"); 
/* 113 */       if (size == 0L) return result; 
/* 114 */       type = (valueType == 0) ? din.readByte() : valueType;
/*     */     } 
/* 116 */     JsonValue prev = null;
/* 117 */     long c = 0L;
/* 118 */     while (din.available() > 0 && type != 93) {
/* 119 */       JsonValue val = parse(din, type);
/* 120 */       val.parent = result;
/* 121 */       if (prev != null) {
/* 122 */         val.prev = prev;
/* 123 */         prev.next = val;
/* 124 */         result.size++;
/*     */       } else {
/* 126 */         result.child = val;
/* 127 */         result.size = 1;
/*     */       } 
/* 129 */       prev = val;
/* 130 */       if (size > 0L && ++c >= size)
/* 131 */         break;  type = (valueType == 0) ? din.readByte() : valueType;
/*     */     } 
/* 133 */     return result;
/*     */   }
/*     */   
/*     */   protected JsonValue parseObject(DataInputStream din) throws IOException {
/* 137 */     JsonValue result = new JsonValue(JsonValue.ValueType.object);
/* 138 */     byte type = din.readByte();
/* 139 */     byte valueType = 0;
/* 140 */     if (type == 36) {
/* 141 */       valueType = din.readByte();
/* 142 */       type = din.readByte();
/*     */     } 
/* 144 */     long size = -1L;
/* 145 */     if (type == 35) {
/* 146 */       size = parseSize(din, false, -1L);
/* 147 */       if (size < 0L) throw new GdxRuntimeException("Unrecognized data type"); 
/* 148 */       if (size == 0L) return result; 
/* 149 */       type = din.readByte();
/*     */     } 
/* 151 */     JsonValue prev = null;
/* 152 */     long c = 0L;
/* 153 */     while (din.available() > 0 && type != 125) {
/* 154 */       String key = parseString(din, true, type);
/* 155 */       JsonValue child = parse(din, (valueType == 0) ? din.readByte() : valueType);
/* 156 */       child.setName(key);
/* 157 */       child.parent = result;
/* 158 */       if (prev != null) {
/* 159 */         child.prev = prev;
/* 160 */         prev.next = child;
/* 161 */         result.size++;
/*     */       } else {
/* 163 */         result.child = child;
/* 164 */         result.size = 1;
/*     */       } 
/* 166 */       prev = child;
/* 167 */       if (size > 0L && ++c >= size)
/* 168 */         break;  type = din.readByte();
/*     */     } 
/* 170 */     return result;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected JsonValue parseData(DataInputStream din, byte blockType) throws IOException {
/* 176 */     byte dataType = din.readByte();
/* 177 */     long size = (blockType == 65) ? readUInt(din) : readUChar(din);
/* 178 */     JsonValue result = new JsonValue(JsonValue.ValueType.array);
/* 179 */     JsonValue prev = null; long i;
/* 180 */     for (i = 0L; i < size; i++) {
/* 181 */       JsonValue val = parse(din, dataType);
/* 182 */       val.parent = result;
/* 183 */       if (prev != null) {
/* 184 */         prev.next = val;
/* 185 */         result.size++;
/*     */       } else {
/* 187 */         result.child = val;
/* 188 */         result.size = 1;
/*     */       } 
/* 190 */       prev = val;
/*     */     } 
/* 192 */     return result;
/*     */   }
/*     */   
/*     */   protected String parseString(DataInputStream din, byte type) throws IOException {
/* 196 */     return parseString(din, false, type);
/*     */   }
/*     */   
/*     */   protected String parseString(DataInputStream din, boolean sOptional, byte type) throws IOException {
/* 200 */     long size = -1L;
/* 201 */     if (type == 83)
/* 202 */     { size = parseSize(din, true, -1L); }
/* 203 */     else if (type == 115)
/* 204 */     { size = readUChar(din); }
/* 205 */     else if (sOptional) { size = parseSize(din, type, false, -1L); }
/* 206 */      if (size < 0L) throw new GdxRuntimeException("Unrecognized data type, string expected"); 
/* 207 */     return (size > 0L) ? readString(din, size) : "";
/*     */   }
/*     */   
/*     */   protected long parseSize(DataInputStream din, boolean useIntOnError, long defaultValue) throws IOException {
/* 211 */     return parseSize(din, din.readByte(), useIntOnError, defaultValue);
/*     */   }
/*     */ 
/*     */   
/*     */   protected long parseSize(DataInputStream din, byte type, boolean useIntOnError, long defaultValue) throws IOException {
/* 216 */     if (type == 105) return readUChar(din); 
/* 217 */     if (type == 73) return readUShort(din); 
/* 218 */     if (type == 108) return readUInt(din); 
/* 219 */     if (type == 76) return din.readLong(); 
/* 220 */     if (useIntOnError) {
/* 221 */       long result = ((short)type & 0xFF) << 24L;
/* 222 */       result |= ((short)din.readByte() & 0xFF) << 16L;
/* 223 */       result |= ((short)din.readByte() & 0xFF) << 8L;
/* 224 */       result |= ((short)din.readByte() & 0xFF);
/* 225 */       return result;
/*     */     } 
/* 227 */     return defaultValue;
/*     */   }
/*     */   
/*     */   protected short readUChar(DataInputStream din) throws IOException {
/* 231 */     return (short)((short)din.readByte() & 0xFF);
/*     */   }
/*     */   
/*     */   protected int readUShort(DataInputStream din) throws IOException {
/* 235 */     return din.readShort() & 0xFFFF;
/*     */   }
/*     */   
/*     */   protected long readUInt(DataInputStream din) throws IOException {
/* 239 */     return din.readInt() & 0xFFFFFFFFFFFFFFFFL;
/*     */   }
/*     */   
/*     */   protected String readString(DataInputStream din, long size) throws IOException {
/* 243 */     byte[] data = new byte[(int)size];
/* 244 */     din.readFully(data);
/* 245 */     return new String(data, "UTF-8");
/*     */   }
/*     */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\com\badlogic\gd\\utils\UBJsonReader.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */