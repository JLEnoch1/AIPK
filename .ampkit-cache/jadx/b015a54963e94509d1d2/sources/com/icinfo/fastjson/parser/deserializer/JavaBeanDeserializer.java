package com.icinfo.fastjson.parser.deserializer;

import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.JSONObject;
import com.icinfo.fastjson.annotation.JSONField;
import com.icinfo.fastjson.annotation.JSONType;
import com.icinfo.fastjson.parser.DefaultJSONParser;
import com.icinfo.fastjson.parser.Feature;
import com.icinfo.fastjson.parser.JSONLexer;
import com.icinfo.fastjson.parser.JSONLexerBase;
import com.icinfo.fastjson.parser.JSONToken;
import com.icinfo.fastjson.parser.ParseContext;
import com.icinfo.fastjson.parser.ParserConfig;
import com.icinfo.fastjson.util.FieldInfo;
import com.icinfo.fastjson.util.JavaBeanInfo;
import com.icinfo.fastjson.util.TypeUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.ko4;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {
    private final Map<String, FieldDeserializer> alterNameFieldDeserializers;
    private final ParserConfig.AutoTypeCheckHandler autoTypeCheckHandler;
    public final JavaBeanInfo beanInfo;
    public final Class<?> clazz;
    private ConcurrentMap<String, Object> extraFieldDeserializers;
    private Map<String, FieldDeserializer> fieldDeserializerMap;
    private final FieldDeserializer[] fieldDeserializers;
    private transient long[] hashArray;
    private transient short[] hashArrayMapping;
    private transient long[] smartMatchHashArray;
    private transient short[] smartMatchHashArrayMapping;
    public final FieldDeserializer[] sortedFieldDeserializers;

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls) {
        this(parserConfig, cls, cls);
    }

    private Object createFactoryInstance(ParserConfig parserConfig, Object obj) {
        return this.beanInfo.factoryMethod.invoke(null, obj);
    }

    public static JavaBeanDeserializer getSeeAlso(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, String str) {
        JSONType jSONType = javaBeanInfo.jsonType;
        if (jSONType == null) {
            return null;
        }
        for (Class<?> cls : jSONType.seeAlso()) {
            ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
            if (deserializer instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer javaBeanDeserializer = (JavaBeanDeserializer) deserializer;
                JavaBeanInfo javaBeanInfo2 = javaBeanDeserializer.beanInfo;
                if (javaBeanInfo2.typeName.equals(str)) {
                    return javaBeanDeserializer;
                }
                JavaBeanDeserializer seeAlso = getSeeAlso(parserConfig, javaBeanInfo2, str);
                if (seeAlso != null) {
                    return seeAlso;
                }
            }
        }
        return null;
    }

    public static boolean isSetFlag(int i, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        int i2 = i / 32;
        int i3 = i % 32;
        if (i2 < iArr.length) {
            if (((1 << i3) & iArr[i2]) != 0) {
                return true;
            }
        }
        return false;
    }

    public static void parseArray(Collection collection, ObjectDeserializer objectDeserializer, DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
        int i = jSONLexerBase.token();
        if (i == 8) {
            jSONLexerBase.nextToken(16);
            jSONLexerBase.token();
            return;
        }
        if (i != 14) {
            defaultJSONParser.throwException(i);
        }
        if (jSONLexerBase.getCurrent() == '[') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(14);
        } else {
            jSONLexerBase.nextToken(14);
        }
        if (jSONLexerBase.token() == 15) {
            jSONLexerBase.nextToken();
            return;
        }
        int i2 = 0;
        while (true) {
            collection.add(objectDeserializer.deserialze(defaultJSONParser, type, Integer.valueOf(i2)));
            i2++;
            if (jSONLexerBase.token() != 16) {
                break;
            }
            if (jSONLexerBase.getCurrent() == '[') {
                jSONLexerBase.next();
                jSONLexerBase.setToken(14);
            } else {
                jSONLexerBase.nextToken(14);
            }
        }
        int i3 = jSONLexerBase.token();
        if (i3 != 15) {
            defaultJSONParser.throwException(i3);
        }
        if (jSONLexerBase.getCurrent() != ',') {
            jSONLexerBase.nextToken(16);
        } else {
            jSONLexerBase.next();
            jSONLexerBase.setToken(16);
        }
    }

    public void check(JSONLexer jSONLexer, int i) {
        if (jSONLexer.token() != i) {
            throw new JSONException("syntax error");
        }
    }

    public Object createInstance(DefaultJSONParser defaultJSONParser, Type type) {
        Object objNewInstance;
        ParseContext parseContext;
        if ((type instanceof Class) && this.clazz.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject());
        }
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        Constructor<?> constructor = javaBeanInfo.defaultConstructor;
        Object obj = null;
        if (constructor == null && javaBeanInfo.factoryMethod == null) {
            return null;
        }
        Method method = javaBeanInfo.factoryMethod;
        if (method != null && javaBeanInfo.defaultConstructorParameterSize > 0) {
            return null;
        }
        try {
            if (javaBeanInfo.defaultConstructorParameterSize == 0) {
                objNewInstance = constructor != null ? constructor.newInstance(new Object[0]) : method.invoke(null, new Object[0]);
            } else {
                ParseContext context = defaultJSONParser.getContext();
                if (context == null || context.object == null) {
                    throw new JSONException("can't create non-static inner class instance.");
                }
                if (!(type instanceof Class)) {
                    throw new JSONException("can't create non-static inner class instance.");
                }
                String name = ((Class) type).getName();
                String strSubstring = name.substring(0, name.lastIndexOf(36));
                Object obj2 = context.object;
                String name2 = obj2.getClass().getName();
                if (name2.equals(strSubstring) || (parseContext = context.parent) == null || parseContext.object == null || !("java.util.ArrayList".equals(name2) || "java.util.List".equals(name2) || "java.util.Collection".equals(name2) || "java.util.Map".equals(name2) || "java.util.HashMap".equals(name2))) {
                    obj = obj2;
                } else if (parseContext.object.getClass().getName().equals(strSubstring)) {
                    obj = parseContext.object;
                }
                if (obj == null || ((obj instanceof Collection) && ((Collection) obj).isEmpty())) {
                    throw new JSONException("can't create non-static inner class instance.");
                }
                objNewInstance = constructor.newInstance(obj);
            }
            if (defaultJSONParser != null && defaultJSONParser.lexer.isEnabled(Feature.InitStringFieldAsEmpty)) {
                for (FieldInfo fieldInfo : this.beanInfo.fields) {
                    if (fieldInfo.fieldClass == String.class) {
                        try {
                            fieldInfo.set(objNewInstance, "");
                        } catch (Exception e) {
                            StringBuilder sbA = ko4.a("create instance error, class ");
                            sbA.append(this.clazz.getName());
                            throw new JSONException(sbA.toString(), e);
                        }
                    }
                }
            }
            return objNewInstance;
        } catch (JSONException e2) {
            throw e2;
        } catch (Exception e3) {
            StringBuilder sbA2 = ko4.a("create instance error, class ");
            sbA2.append(this.clazz.getName());
            throw new JSONException(sbA2.toString(), e3);
        }
    }

    @Override // com.icinfo.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, 0);
    }

    public <T> T deserialzeArrayMapping(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2) {
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() != 14) {
            throw new JSONException("error");
        }
        String strScanTypeName = jSONLexer.scanTypeName(defaultJSONParser.symbolTable);
        if (strScanTypeName != null) {
            ObjectDeserializer seeAlso = getSeeAlso(defaultJSONParser.getConfig(), this.beanInfo, strScanTypeName);
            if (seeAlso == null) {
                seeAlso = defaultJSONParser.getConfig().getDeserializer(defaultJSONParser.getConfig().checkAutoType(strScanTypeName, TypeUtils.getClass(type), jSONLexer.getFeatures()));
            }
            if (seeAlso instanceof JavaBeanDeserializer) {
                return (T) ((JavaBeanDeserializer) seeAlso).deserialzeArrayMapping(defaultJSONParser, type, obj, obj2);
            }
        }
        T t = (T) createInstance(defaultJSONParser, type);
        int length = this.sortedFieldDeserializers.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char c2 = i == length + (-1) ? ']' : ',';
            FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i];
            Class<?> cls = fieldDeserializer.fieldInfo.fieldClass;
            if (cls == Integer.TYPE) {
                fieldDeserializer.setValue((Object) t, jSONLexer.scanInt(c2));
            } else if (cls == String.class) {
                fieldDeserializer.setValue((Object) t, jSONLexer.scanString(c2));
            } else if (cls == Long.TYPE) {
                fieldDeserializer.setValue(t, jSONLexer.scanLong(c2));
            } else if (cls.isEnum()) {
                char current = jSONLexer.getCurrent();
                fieldDeserializer.setValue(t, (current == '\"' || current == 'n') ? jSONLexer.scanEnum(cls, defaultJSONParser.getSymbolTable(), c2) : (current < '0' || current > '9') ? scanEnum(jSONLexer, c2) : ((EnumDeserializer) ((DefaultFieldDeserializer) fieldDeserializer).getFieldValueDeserilizer(defaultJSONParser.getConfig())).valueOf(jSONLexer.scanInt(c2)));
            } else if (cls == Boolean.TYPE) {
                fieldDeserializer.setValue(t, jSONLexer.scanBoolean(c2));
            } else if (cls == Float.TYPE) {
                fieldDeserializer.setValue(t, Float.valueOf(jSONLexer.scanFloat(c2)));
            } else if (cls == Double.TYPE) {
                fieldDeserializer.setValue(t, Double.valueOf(jSONLexer.scanDouble(c2)));
            } else if (cls == Date.class && jSONLexer.getCurrent() == '1') {
                fieldDeserializer.setValue(t, new Date(jSONLexer.scanLong(c2)));
            } else if (cls == BigDecimal.class) {
                fieldDeserializer.setValue(t, jSONLexer.scanDecimal(c2));
            } else {
                jSONLexer.nextToken(14);
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                fieldDeserializer.setValue(t, defaultJSONParser.parseObject(fieldInfo.fieldType, fieldInfo.name));
                if (jSONLexer.token() == 15) {
                    break;
                }
                check(jSONLexer, c2 == ']' ? 15 : 16);
            }
            i++;
        }
        jSONLexer.nextToken(16);
        return t;
    }

    @Override // com.icinfo.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    public FieldDeserializer getFieldDeserializer(String str) {
        return getFieldDeserializer(str, null);
    }

    public Type getFieldType(int i) {
        return this.sortedFieldDeserializers[i].fieldInfo.fieldType;
    }

    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map) {
        return parseField(defaultJSONParser, str, obj, type, map, null);
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i) {
        return parseRest(defaultJSONParser, type, obj, obj2, i, new int[0]);
    }

    public Enum<?> scanEnum(JSONLexer jSONLexer, char c2) {
        StringBuilder sbA = ko4.a("illegal enum. ");
        sbA.append(jSONLexer.info());
        throw new JSONException(sbA.toString());
    }

    public FieldDeserializer smartMatch(String str) {
        return smartMatch(str, null);
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this(parserConfig, JavaBeanInfo.build(cls, type, parserConfig.propertyNamingStrategy, parserConfig.fieldBased, parserConfig.compatibleWithJavaBean, parserConfig.isJacksonCompatible()));
    }

    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, int i) {
        return (T) deserialze(defaultJSONParser, type, obj, null, i, null);
    }

    public FieldDeserializer getFieldDeserializer(String str, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        if (str == null) {
            return null;
        }
        Map<String, FieldDeserializer> map = this.fieldDeserializerMap;
        if (map != null && (fieldDeserializer = map.get(str)) != null) {
            return fieldDeserializer;
        }
        int length = this.sortedFieldDeserializers.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedFieldDeserializers[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    if (isSetFlag(i2, iArr)) {
                        return null;
                    }
                    return this.sortedFieldDeserializers[i2];
                }
                length = i2 - 1;
            }
        }
        Map<String, FieldDeserializer> map2 = this.alterNameFieldDeserializers;
        if (map2 != null) {
            return map2.get(str);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0125  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        JSONLexer jSONLexer;
        ?? r17;
        FieldDeserializer defaultFieldDeserializer;
        FieldDeserializer fieldDeserializer2;
        Field[] fieldArr;
        JSONLexer jSONLexer2 = defaultJSONParser.lexer;
        int i = Feature.DisableFieldSmartMatch.mask;
        int i2 = Feature.InitStringFieldAsEmpty.mask;
        FieldDeserializer fieldDeserializer3 = (jSONLexer2.isEnabled(i) || (i & this.beanInfo.parserFeatures) != 0) ? getFieldDeserializer(str) : (jSONLexer2.isEnabled(i2) || (this.beanInfo.parserFeatures & i2) != 0) ? smartMatch(str) : smartMatch(str, iArr);
        int i3 = Feature.SupportNonPublicField.mask;
        if (fieldDeserializer3 == null && (jSONLexer2.isEnabled(i3) || (i3 & this.beanInfo.parserFeatures) != 0)) {
            if (this.extraFieldDeserializers == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> superclass = this.clazz; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    Field[] declaredFields = superclass.getDeclaredFields();
                    int length = declaredFields.length;
                    int i4 = 0;
                    while (i4 < length) {
                        Field field = declaredFields[i4];
                        String name = field.getName();
                        if (getFieldDeserializer(name) != null) {
                            fieldDeserializer2 = fieldDeserializer3;
                            fieldArr = declaredFields;
                        } else {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                fieldDeserializer2 = fieldDeserializer3;
                                JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                                if (jSONField != null) {
                                    String strName = jSONField.name();
                                    fieldArr = declaredFields;
                                    if (!"".equals(strName)) {
                                        name = strName;
                                    }
                                } else {
                                    fieldArr = declaredFields;
                                }
                                concurrentHashMap.put(name, field);
                            }
                        }
                        i4++;
                        fieldDeserializer3 = fieldDeserializer2;
                        declaredFields = fieldArr;
                    }
                }
                fieldDeserializer = fieldDeserializer3;
                this.extraFieldDeserializers = concurrentHashMap;
            } else {
                fieldDeserializer = fieldDeserializer3;
            }
            Object obj2 = this.extraFieldDeserializers.get(str);
            if (obj2 != null) {
                if (obj2 instanceof FieldDeserializer) {
                    defaultFieldDeserializer = (FieldDeserializer) obj2;
                    jSONLexer = jSONLexer2;
                    r17 = 1;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    r17 = 1;
                    jSONLexer = jSONLexer2;
                    defaultFieldDeserializer = new DefaultFieldDeserializer(defaultJSONParser.getConfig(), this.clazz, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0, 0));
                    this.extraFieldDeserializers.put(str, defaultFieldDeserializer);
                }
            }
            if (defaultFieldDeserializer == null) {
                JSONLexer jSONLexer3 = jSONLexer;
                int i5 = 0;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i5 >= fieldDeserializerArr.length) {
                        i5 = -1;
                        break;
                    }
                    if (fieldDeserializerArr[i5] == defaultFieldDeserializer) {
                        break;
                    }
                    i5++;
                }
                if (i5 != -1 && iArr != null && str.startsWith(HXBridgeUtil.UNDERLINE_STR) && isSetFlag(i5, iArr)) {
                    defaultJSONParser.parseExtra(obj, str);
                    return false;
                }
                jSONLexer3.nextTokenWithColon(defaultFieldDeserializer.getFastMatchToken());
                defaultFieldDeserializer.parseField(defaultJSONParser, obj, type, map);
                if (iArr != null) {
                    int i6 = i5 / 32;
                    iArr[i6] = iArr[i6] | (r17 << (i5 % 32));
                }
                return r17;
            }
            if (!jSONLexer.isEnabled(Feature.IgnoreNotMatch)) {
                StringBuilder sbA = ko4.a("setter not found, class ");
                sbA.append(this.clazz.getName());
                sbA.append(", property ");
                sbA.append(str);
                throw new JSONException(sbA.toString());
            }
            int i7 = 0;
            int i8 = -1;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                if (i7 >= fieldDeserializerArr2.length) {
                    break;
                }
                FieldDeserializer fieldDeserializer4 = fieldDeserializerArr2[i7];
                FieldInfo fieldInfo = fieldDeserializer4.fieldInfo;
                if (fieldInfo.unwrapped && (fieldDeserializer4 instanceof DefaultFieldDeserializer)) {
                    if (fieldInfo.field != null) {
                        DefaultFieldDeserializer defaultFieldDeserializer2 = (DefaultFieldDeserializer) fieldDeserializer4;
                        ObjectDeserializer fieldValueDeserilizer = defaultFieldDeserializer2.getFieldValueDeserilizer(defaultJSONParser.getConfig());
                        if (fieldValueDeserilizer instanceof JavaBeanDeserializer) {
                            FieldDeserializer fieldDeserializer5 = ((JavaBeanDeserializer) fieldValueDeserilizer).getFieldDeserializer(str);
                            if (fieldDeserializer5 != null) {
                                try {
                                    Object objCreateInstance = fieldInfo.field.get(obj);
                                    if (objCreateInstance == null) {
                                        objCreateInstance = ((JavaBeanDeserializer) fieldValueDeserilizer).createInstance(defaultJSONParser, fieldInfo.fieldType);
                                        fieldDeserializer4.setValue(obj, objCreateInstance);
                                    }
                                    jSONLexer.nextTokenWithColon(defaultFieldDeserializer2.getFastMatchToken());
                                    fieldDeserializer5.parseField(defaultJSONParser, objCreateInstance, type, map);
                                    i8 = i7;
                                } catch (Exception e) {
                                    throw new JSONException("parse unwrapped field error.", e);
                                }
                            } else {
                                continue;
                            }
                        } else if (fieldValueDeserilizer instanceof MapDeserializer) {
                            MapDeserializer mapDeserializer = (MapDeserializer) fieldValueDeserilizer;
                            try {
                                Map<Object, Object> mapCreateMap = (Map) fieldInfo.field.get(obj);
                                if (mapCreateMap == null) {
                                    mapCreateMap = mapDeserializer.createMap(fieldInfo.fieldType);
                                    fieldDeserializer4.setValue(obj, mapCreateMap);
                                }
                                jSONLexer.nextTokenWithColon();
                                mapCreateMap.put(str, defaultJSONParser.parse(str));
                                i8 = i7;
                            } catch (Exception e2) {
                                throw new JSONException("parse unwrapped field error.", e2);
                            }
                        } else {
                            continue;
                        }
                    } else if (fieldInfo.method.getParameterTypes().length == 2) {
                        jSONLexer.nextTokenWithColon();
                        Object obj3 = defaultJSONParser.parse(str);
                        try {
                            Method method = fieldInfo.method;
                            Object[] objArr = new Object[2];
                            objArr[0] = str;
                            objArr[r17] = obj3;
                            method.invoke(obj, objArr);
                            i8 = i7;
                        } catch (Exception e3) {
                            throw new JSONException("parse unwrapped field error.", e3);
                        }
                    } else {
                        continue;
                    }
                }
                i7++;
            }
            if (i8 == -1) {
                defaultJSONParser.parseExtra(obj, str);
                return false;
            }
            if (iArr != null) {
                int i9 = i8 / 32;
                iArr[i9] = iArr[i9] | (r17 << (i8 % 32));
            }
            return r17;
        }
        fieldDeserializer = fieldDeserializer3;
        jSONLexer = jSONLexer2;
        r17 = 1;
        defaultFieldDeserializer = fieldDeserializer;
        if (defaultFieldDeserializer == null) {
        }
    }

    public Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i, int[] iArr) {
        return deserialze(defaultJSONParser, type, obj, obj2, i, iArr);
    }

    public Enum scanEnum(JSONLexerBase jSONLexerBase, char[] cArr, ObjectDeserializer objectDeserializer) {
        EnumDeserializer enumDeserializer = objectDeserializer instanceof EnumDeserializer ? (EnumDeserializer) objectDeserializer : null;
        if (enumDeserializer == null) {
            jSONLexerBase.matchStat = -1;
            return null;
        }
        long jScanEnumSymbol = jSONLexerBase.scanEnumSymbol(cArr);
        if (jSONLexerBase.matchStat <= 0) {
            return null;
        }
        Enum enumByHashCode = enumDeserializer.getEnumByHashCode(jScanEnumSymbol);
        if (enumByHashCode == null) {
            if (jScanEnumSymbol == -3750763034362895579L) {
                return null;
            }
            if (jSONLexerBase.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                StringBuilder sbA = ko4.a("not match enum value, ");
                sbA.append(enumDeserializer.enumClass);
                throw new JSONException(sbA.toString());
            }
        }
        return enumByHashCode;
    }

    public FieldDeserializer smartMatch(String str, int[] iArr) {
        boolean zStartsWith;
        if (str == null) {
            return null;
        }
        FieldDeserializer fieldDeserializer = getFieldDeserializer(str, iArr);
        if (fieldDeserializer == null) {
            int i = 0;
            if (this.smartMatchHashArray == null) {
                long[] jArr = new long[this.sortedFieldDeserializers.length];
                int i2 = 0;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i2 >= fieldDeserializerArr.length) {
                        break;
                    }
                    jArr[i2] = fieldDeserializerArr[i2].fieldInfo.nameHashCode;
                    i2++;
                }
                Arrays.sort(jArr);
                this.smartMatchHashArray = jArr;
            }
            int iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_lower(str));
            if (iBinarySearch < 0) {
                iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_extract(str));
            }
            if (iBinarySearch < 0) {
                zStartsWith = str.startsWith("is");
                if (zStartsWith) {
                    iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_extract(str.substring(2)));
                }
            } else {
                zStartsWith = false;
            }
            if (iBinarySearch >= 0) {
                if (this.smartMatchHashArrayMapping == null) {
                    short[] sArr = new short[this.smartMatchHashArray.length];
                    Arrays.fill(sArr, (short) -1);
                    while (true) {
                        FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                        if (i >= fieldDeserializerArr2.length) {
                            break;
                        }
                        int iBinarySearch2 = Arrays.binarySearch(this.smartMatchHashArray, fieldDeserializerArr2[i].fieldInfo.nameHashCode);
                        if (iBinarySearch2 >= 0) {
                            sArr[iBinarySearch2] = (short) i;
                        }
                        i++;
                    }
                    this.smartMatchHashArrayMapping = sArr;
                }
                short s = this.smartMatchHashArrayMapping[iBinarySearch];
                if (s != -1 && !isSetFlag(s, iArr)) {
                    fieldDeserializer = this.sortedFieldDeserializers[s];
                }
            }
            if (fieldDeserializer != null) {
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                if ((fieldInfo.parserFeatures & Feature.DisableFieldSmartMatch.mask) != 0) {
                    return null;
                }
                Class<?> cls = fieldInfo.fieldClass;
                if (zStartsWith && cls != Boolean.TYPE && cls != Boolean.class) {
                    return null;
                }
            }
        }
        return fieldDeserializer;
    }

    /* JADX WARN: Code restructure failed: missing block: B:286:0x0353, code lost:
    
        if (r6 == (-2)) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x04cb, code lost:
    
        r7 = r28;
        r1 = getSeeAlso(r7, r35.beanInfo, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x04d3, code lost:
    
        if (r1 != null) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x04d5, code lost:
    
        r1 = com.icinfo.fastjson.util.TypeUtils.getClass(r37);
        r2 = r35.autoTypeCheckHandler;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x04db, code lost:
    
        if (r2 == null) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x04dd, code lost:
    
        r2 = r2.handler(r0, r1, r11.getFeatures());
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x04e6, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x04e7, code lost:
    
        if (r2 != null) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x04e9, code lost:
    
        r1 = r7.checkAutoType(r0, r1, r11.getFeatures());
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x04f2, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x04fb, code lost:
    
        r2 = r1;
        r1 = r36.getConfig().getDeserializer(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0501, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0502, code lost:
    
        r2 = (T) r1.deserialze(r36, r2, r38);
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0508, code lost:
    
        if ((r1 instanceof com.icinfo.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x050a, code lost:
    
        r1 = (com.icinfo.fastjson.parser.deserializer.JavaBeanDeserializer) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x050c, code lost:
    
        if (r14 == null) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x050e, code lost:
    
        r1 = r1.getFieldDeserializer(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0512, code lost:
    
        if (r1 == null) goto L394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0514, code lost:
    
        r1.setValue((java.lang.Object) r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0517, code lost:
    
        if (r3 == null) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x0519, code lost:
    
        r3.object = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x051d, code lost:
    
        r36.setContext(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x0520, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0530, code lost:
    
        r16 = r4;
        r6 = r27;
        r33 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:674:0x094f, code lost:
    
        throw new com.icinfo.fastjson.JSONException("syntax error, unexpect token " + com.icinfo.fastjson.parser.JSONToken.name(r11.token()));
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x057b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x062a A[Catch: all -> 0x0660, TryCatch #0 {all -> 0x0660, blocks: (B:433:0x05cc, B:437:0x05e5, B:462:0x062a, B:464:0x063a, B:439:0x05ed, B:441:0x05f1, B:443:0x05f5, B:445:0x05f9, B:447:0x05fd, B:449:0x0601, B:453:0x060b, B:455:0x0613, B:457:0x061a, B:459:0x061f, B:460:0x0625, B:470:0x0657), top: B:692:0x05cc }] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x06b0 A[Catch: all -> 0x0958, TryCatch #17 {all -> 0x0958, blocks: (B:672:0x091c, B:486:0x06a4, B:489:0x06b0, B:491:0x06b6, B:667:0x090c, B:669:0x0914, B:673:0x0931, B:674:0x094f, B:477:0x0683, B:479:0x0689, B:481:0x068f, B:484:0x069c, B:675:0x0950, B:676:0x0957), top: B:719:0x091c }] */
    /* JADX WARN: Removed duplicated region for block: B:621:0x0847 A[Catch: Exception -> 0x087a, all -> 0x08d5, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x08d5, blocks: (B:495:0x06c1, B:502:0x06d3, B:505:0x06db, B:506:0x06df, B:508:0x06e2, B:510:0x06ea, B:512:0x06f8, B:553:0x077c, B:515:0x0702, B:517:0x0707, B:518:0x070c, B:520:0x0710, B:521:0x0715, B:523:0x0719, B:524:0x071e, B:526:0x0722, B:527:0x0727, B:529:0x072b, B:530:0x0730, B:532:0x0734, B:535:0x073b, B:538:0x0746, B:540:0x074e, B:542:0x0751, B:544:0x0757, B:546:0x075f, B:548:0x0763, B:550:0x076d, B:552:0x0778, B:586:0x07f2, B:588:0x07f8, B:591:0x07fd, B:593:0x0800, B:595:0x0804, B:597:0x080a, B:599:0x080d, B:605:0x081d, B:607:0x0823, B:632:0x087b, B:633:0x08a1, B:621:0x0847, B:634:0x08a2, B:637:0x08a7, B:641:0x08af, B:642:0x08cd, B:555:0x0788, B:557:0x0793, B:559:0x079d, B:561:0x07a3, B:562:0x07a9, B:564:0x07ad, B:565:0x07b3, B:567:0x07b7, B:568:0x07bd, B:570:0x07c1, B:571:0x07c6, B:573:0x07ca, B:574:0x07cf, B:576:0x07d3, B:577:0x07d8, B:579:0x07dc, B:581:0x07e1, B:584:0x07eb), top: B:710:0x06bf, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:686:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x081d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:734:0x0645 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i, int[] iArr) throws Throwable {
        Object objCreateInstance;
        int i2;
        String str;
        Object obj3;
        int[] iArr2;
        ParseContext context;
        HashMap map;
        int i3;
        ParseContext parseContext;
        FieldDeserializer[] fieldDeserializerArr;
        int[] iArr3;
        int i4;
        FieldDeserializer fieldDeserializer;
        FieldInfo fieldInfo;
        Class<?> cls;
        JSONField annotation;
        boolean z;
        Object obj4;
        HashMap map2;
        ParserConfig parserConfig;
        Object objTrim;
        boolean z2;
        ParseContext parseContext2;
        int[] iArr4;
        Class<Integer> cls2;
        int i5;
        Object obj5;
        Type type2;
        Class<String> cls3;
        ParserConfig parserConfig2;
        Class<String> cls4;
        Class<Integer> cls5;
        int i6;
        ParserConfig parserConfig3;
        boolean z3;
        ParserConfig parserConfig4;
        String strScanSymbol;
        ParserConfig parserConfig5;
        Object obj6;
        HashMap map3;
        HashMap map4;
        Class<String> cls6;
        int i7;
        Class<String> cls7;
        Class<String> cls8;
        Object[] objArr;
        Object objInvoke;
        boolean z4;
        FieldInfo[] fieldInfoArr;
        FieldInfo[] fieldInfoArr2;
        Class<String> cls9;
        Object obj7;
        Object obj8;
        char[] cArr;
        FieldInfo fieldInfo2;
        FieldInfo fieldInfo3;
        if (type != JSON.class && type != JSONObject.class) {
            JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
            ParserConfig config = defaultJSONParser.getConfig();
            int i8 = jSONLexerBase.token();
            ParseContext parseContext3 = null;
            if (i8 == 8) {
                jSONLexerBase.nextToken(16);
                return null;
            }
            ParseContext context2 = defaultJSONParser.getContext();
            if (obj2 != null && context2 != null) {
                context2 = context2.parent;
            }
            ParseContext parseContext4 = context2;
            try {
            } catch (Throwable th) {
                th = th;
            }
            if (i8 == 13) {
                jSONLexerBase.nextToken(16);
                T t = obj2 == null ? (T) createInstance(defaultJSONParser, type) : (T) obj2;
                defaultJSONParser.setContext(parseContext4);
                return t;
            }
            if (i8 == 14) {
                Feature feature = Feature.SupportArrayToBean;
                int i9 = feature.mask;
                if (((this.beanInfo.parserFeatures & i9) == 0 && !jSONLexerBase.isEnabled(feature) && (i & i9) == 0) ? false : true) {
                    T t2 = (T) deserialzeArrayMapping(defaultJSONParser, type, obj, obj2);
                    defaultJSONParser.setContext(parseContext4);
                    return t2;
                }
            }
            Class<Integer> cls10 = Integer.class;
            Class<String> cls11 = String.class;
            try {
            } catch (Throwable th2) {
                th = th2;
                objCreateInstance = obj2;
                parseContext3 = null;
            }
            if (i8 != 12 && i8 != 16) {
                if (jSONLexerBase.isBlankInput()) {
                    defaultJSONParser.setContext(parseContext4);
                    return null;
                }
                if (i8 == 4) {
                    String strStringVal = jSONLexerBase.stringVal();
                    if (strStringVal.length() == 0) {
                        jSONLexerBase.nextToken();
                        defaultJSONParser.setContext(parseContext4);
                        return null;
                    }
                    JSONType jSONType = this.beanInfo.jsonType;
                    if (jSONType != null) {
                        for (Class<?> cls12 : jSONType.seeAlso()) {
                            if (Enum.class.isAssignableFrom(cls12)) {
                                try {
                                    T t3 = (T) Enum.valueOf(cls12, strStringVal);
                                    defaultJSONParser.setContext(parseContext4);
                                    return t3;
                                } catch (IllegalArgumentException unused) {
                                    continue;
                                }
                            }
                        }
                    }
                }
                if (i8 == 14 && jSONLexerBase.getCurrent() == ']') {
                    jSONLexerBase.next();
                    jSONLexerBase.nextToken();
                    defaultJSONParser.setContext(parseContext4);
                    return null;
                }
                JavaBeanInfo javaBeanInfo = this.beanInfo;
                if (javaBeanInfo.factoryMethod != null) {
                    FieldInfo[] fieldInfoArr3 = javaBeanInfo.fields;
                    if (fieldInfoArr3.length == 1) {
                        try {
                            Class<?> cls13 = fieldInfoArr3[0].fieldClass;
                            if (cls13 == cls10) {
                                if (i8 == 2) {
                                    int iIntValue = jSONLexerBase.intValue();
                                    jSONLexerBase.nextToken();
                                    T t4 = (T) createFactoryInstance(config, Integer.valueOf(iIntValue));
                                    defaultJSONParser.setContext(parseContext4);
                                    return t4;
                                }
                            } else if (cls13 == cls11 && i8 == 4) {
                                String strStringVal2 = jSONLexerBase.stringVal();
                                jSONLexerBase.nextToken();
                                T t5 = (T) createFactoryInstance(config, strStringVal2);
                                defaultJSONParser.setContext(parseContext4);
                                return t5;
                            }
                        } catch (Exception e) {
                            throw new JSONException(e.getMessage(), e);
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append("syntax error, expect {, actual ");
                sb.append(jSONLexerBase.tokenName());
                sb.append(", pos ");
                sb.append(jSONLexerBase.pos());
                if (obj instanceof String) {
                    sb.append(", fieldName ");
                    sb.append(obj);
                }
                sb.append(", fastjson-version ");
                sb.append(JSON.VERSION);
                throw new JSONException(sb.toString());
            }
            try {
                if (defaultJSONParser.resolveStatus == 2) {
                    i2 = 0;
                    defaultJSONParser.resolveStatus = 0;
                } else {
                    i2 = 0;
                }
                str = this.beanInfo.typeKey;
                obj3 = obj2;
                iArr2 = iArr;
                context = null;
                map = null;
                i3 = 0;
            } catch (Throwable th3) {
                th = th3;
                parseContext3 = null;
                objCreateInstance = obj2;
            }
            while (true) {
                try {
                    fieldDeserializerArr = this.sortedFieldDeserializers;
                    iArr3 = iArr2;
                } catch (Throwable th4) {
                    th = th4;
                    objCreateInstance = obj3;
                }
                if (i3 >= fieldDeserializerArr.length || i2 >= 16) {
                    i4 = i3;
                    fieldDeserializer = null;
                    fieldInfo = null;
                    cls = null;
                    annotation = null;
                } else {
                    try {
                        fieldDeserializer = fieldDeserializerArr[i3];
                        fieldInfo2 = fieldDeserializer.fieldInfo;
                        i4 = i3;
                        cls = fieldInfo2.fieldClass;
                        annotation = fieldInfo2.getAnnotation();
                    } catch (Throwable th5) {
                        th = th5;
                        objCreateInstance = obj3;
                    }
                    if (annotation != null) {
                        fieldInfo3 = fieldInfo2;
                        if (fieldDeserializer instanceof DefaultFieldDeserializer) {
                            z = ((DefaultFieldDeserializer) fieldDeserializer).customDeserilizer;
                            fieldInfo = fieldInfo3;
                            if (fieldDeserializer == null) {
                                map2 = map;
                                try {
                                    cArr = fieldInfo.name_chars;
                                } catch (Throwable th6) {
                                    th = th6;
                                    obj4 = obj3;
                                    parseContext3 = context;
                                    objCreateInstance = obj4;
                                    if (parseContext3 != null) {
                                    }
                                    defaultJSONParser.setContext(parseContext4);
                                    throw th;
                                }
                                if (!z || !jSONLexerBase.matchField(cArr)) {
                                    obj4 = obj3;
                                    parserConfig = config;
                                    if (cls != Integer.TYPE && cls != cls10) {
                                        if (cls == Long.TYPE || cls == Long.class) {
                                            long jScanFieldLong = jSONLexerBase.scanFieldLong(cArr);
                                            objTrim = (jScanFieldLong == 0 && jSONLexerBase.matchStat == 5) ? null : Long.valueOf(jScanFieldLong);
                                            int i10 = jSONLexerBase.matchStat;
                                            if (i10 > 0) {
                                                z2 = true;
                                                z3 = true;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                    parserConfig5 = parserConfig4;
                                                    obj6 = objCreateInstance;
                                                    map3 = map2;
                                                    parseContext2 = context;
                                                    iArr4 = iArr3;
                                                    if (z2) {
                                                    }
                                                }
                                            } else {
                                                if (i10 == -2) {
                                                    type2 = type;
                                                    i5 = i2 + 1;
                                                    cls2 = cls10;
                                                    obj5 = obj4;
                                                    map = map2;
                                                    parserConfig2 = parserConfig;
                                                    iArr4 = iArr3;
                                                    parseContext2 = context;
                                                    cls3 = cls11;
                                                    cls11 = cls3;
                                                    i3 = i4 + 1;
                                                    obj3 = obj5;
                                                    i2 = i5;
                                                    cls10 = cls2;
                                                    iArr2 = iArr4;
                                                    context = parseContext2;
                                                    config = parserConfig2;
                                                }
                                                z2 = false;
                                                z3 = false;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            }
                                        } else if (cls == cls11) {
                                            objTrim = jSONLexerBase.scanFieldString(cArr);
                                            int i11 = jSONLexerBase.matchStat;
                                            if (i11 > 0) {
                                                z2 = true;
                                                z3 = true;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            } else {
                                                if (i11 == -2) {
                                                    type2 = type;
                                                    i5 = i2 + 1;
                                                    cls2 = cls10;
                                                    obj5 = obj4;
                                                    map = map2;
                                                    parserConfig2 = parserConfig;
                                                    iArr4 = iArr3;
                                                    parseContext2 = context;
                                                    cls3 = cls11;
                                                    cls11 = cls3;
                                                    i3 = i4 + 1;
                                                    obj3 = obj5;
                                                    i2 = i5;
                                                    cls10 = cls2;
                                                    iArr2 = iArr4;
                                                    context = parseContext2;
                                                    config = parserConfig2;
                                                }
                                                z2 = false;
                                                z3 = false;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            }
                                        } else if (cls == Date.class && fieldInfo.format == null) {
                                            objTrim = jSONLexerBase.scanFieldDate(cArr);
                                            int i12 = jSONLexerBase.matchStat;
                                            if (i12 > 0) {
                                                z2 = true;
                                                z3 = true;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            } else {
                                                if (i12 == -2) {
                                                    type2 = type;
                                                    i5 = i2 + 1;
                                                    cls2 = cls10;
                                                    obj5 = obj4;
                                                    map = map2;
                                                    parserConfig2 = parserConfig;
                                                    iArr4 = iArr3;
                                                    parseContext2 = context;
                                                    cls3 = cls11;
                                                    cls11 = cls3;
                                                    i3 = i4 + 1;
                                                    obj3 = obj5;
                                                    i2 = i5;
                                                    cls10 = cls2;
                                                    iArr2 = iArr4;
                                                    context = parseContext2;
                                                    config = parserConfig2;
                                                }
                                                z2 = false;
                                                z3 = false;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            }
                                        } else if (cls == BigDecimal.class) {
                                            objTrim = jSONLexerBase.scanFieldDecimal(cArr);
                                            int i13 = jSONLexerBase.matchStat;
                                            if (i13 > 0) {
                                                z2 = true;
                                                z3 = true;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            } else {
                                                if (i13 == -2) {
                                                    type2 = type;
                                                    i5 = i2 + 1;
                                                    cls2 = cls10;
                                                    obj5 = obj4;
                                                    map = map2;
                                                    parserConfig2 = parserConfig;
                                                    iArr4 = iArr3;
                                                    parseContext2 = context;
                                                    cls3 = cls11;
                                                    cls11 = cls3;
                                                    i3 = i4 + 1;
                                                    obj3 = obj5;
                                                    i2 = i5;
                                                    cls10 = cls2;
                                                    iArr2 = iArr4;
                                                    context = parseContext2;
                                                    config = parserConfig2;
                                                }
                                                z2 = false;
                                                z3 = false;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            }
                                        } else if (cls == BigInteger.class) {
                                            objTrim = jSONLexerBase.scanFieldBigInteger(cArr);
                                            int i14 = jSONLexerBase.matchStat;
                                            if (i14 > 0) {
                                                z2 = true;
                                                z3 = true;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            } else {
                                                if (i14 == -2) {
                                                    type2 = type;
                                                    i5 = i2 + 1;
                                                    cls2 = cls10;
                                                    obj5 = obj4;
                                                    map = map2;
                                                    parserConfig2 = parserConfig;
                                                    iArr4 = iArr3;
                                                    parseContext2 = context;
                                                    cls3 = cls11;
                                                    cls11 = cls3;
                                                    i3 = i4 + 1;
                                                    obj3 = obj5;
                                                    i2 = i5;
                                                    cls10 = cls2;
                                                    iArr2 = iArr4;
                                                    context = parseContext2;
                                                    config = parserConfig2;
                                                }
                                                z2 = false;
                                                z3 = false;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            }
                                        } else if (cls != Boolean.TYPE && cls != Boolean.class) {
                                            if (cls != Float.TYPE && cls != Float.class) {
                                                if (cls != Double.TYPE && cls != Double.class) {
                                                    if (cls.isEnum() && (defaultJSONParser.getConfig().getDeserializer(cls) instanceof EnumDeserializer) && (annotation == null || annotation.deserializeUsing() == Void.class)) {
                                                        if (fieldDeserializer instanceof DefaultFieldDeserializer) {
                                                            objTrim = scanEnum(jSONLexerBase, cArr, ((DefaultFieldDeserializer) fieldDeserializer).fieldValueDeserilizer);
                                                            int i15 = jSONLexerBase.matchStat;
                                                            if (i15 > 0) {
                                                                z2 = true;
                                                                z3 = true;
                                                                if (z2) {
                                                                }
                                                                if (objCreateInstance == null) {
                                                                }
                                                            } else if (i15 == -2) {
                                                                type2 = type;
                                                                i5 = i2 + 1;
                                                                cls2 = cls10;
                                                                obj5 = obj4;
                                                                map = map2;
                                                                parserConfig2 = parserConfig;
                                                                iArr4 = iArr3;
                                                                parseContext2 = context;
                                                                cls3 = cls11;
                                                                cls11 = cls3;
                                                                i3 = i4 + 1;
                                                                obj3 = obj5;
                                                                i2 = i5;
                                                                cls10 = cls2;
                                                                iArr2 = iArr4;
                                                                context = parseContext2;
                                                                config = parserConfig2;
                                                            }
                                                        }
                                                        z2 = false;
                                                        z3 = false;
                                                        if (z2) {
                                                        }
                                                        if (objCreateInstance == null) {
                                                        }
                                                    } else if (cls == int[].class) {
                                                        objTrim = jSONLexerBase.scanFieldIntArray(cArr);
                                                        int i16 = jSONLexerBase.matchStat;
                                                        if (i16 > 0) {
                                                            z2 = true;
                                                            z3 = true;
                                                            if (z2) {
                                                            }
                                                            if (objCreateInstance == null) {
                                                            }
                                                        } else {
                                                            if (i16 == -2) {
                                                                type2 = type;
                                                                i5 = i2 + 1;
                                                                cls2 = cls10;
                                                                obj5 = obj4;
                                                                map = map2;
                                                                parserConfig2 = parserConfig;
                                                                iArr4 = iArr3;
                                                                parseContext2 = context;
                                                                cls3 = cls11;
                                                                cls11 = cls3;
                                                                i3 = i4 + 1;
                                                                obj3 = obj5;
                                                                i2 = i5;
                                                                cls10 = cls2;
                                                                iArr2 = iArr4;
                                                                context = parseContext2;
                                                                config = parserConfig2;
                                                            }
                                                            z2 = false;
                                                            z3 = false;
                                                            if (z2) {
                                                            }
                                                            if (objCreateInstance == null) {
                                                            }
                                                        }
                                                    } else if (cls == float[].class) {
                                                        objTrim = jSONLexerBase.scanFieldFloatArray(cArr);
                                                        int i17 = jSONLexerBase.matchStat;
                                                        if (i17 > 0) {
                                                            z2 = true;
                                                            z3 = true;
                                                            if (z2) {
                                                            }
                                                            if (objCreateInstance == null) {
                                                            }
                                                        } else {
                                                            if (i17 == -2) {
                                                                type2 = type;
                                                                i5 = i2 + 1;
                                                                cls2 = cls10;
                                                                obj5 = obj4;
                                                                map = map2;
                                                                parserConfig2 = parserConfig;
                                                                iArr4 = iArr3;
                                                                parseContext2 = context;
                                                                cls3 = cls11;
                                                                cls11 = cls3;
                                                                i3 = i4 + 1;
                                                                obj3 = obj5;
                                                                i2 = i5;
                                                                cls10 = cls2;
                                                                iArr2 = iArr4;
                                                                context = parseContext2;
                                                                config = parserConfig2;
                                                            }
                                                            z2 = false;
                                                            z3 = false;
                                                            if (z2) {
                                                            }
                                                            if (objCreateInstance == null) {
                                                            }
                                                        }
                                                    } else if (cls == float[][].class) {
                                                        objTrim = jSONLexerBase.scanFieldFloatArray2(cArr);
                                                        int i18 = jSONLexerBase.matchStat;
                                                        if (i18 > 0) {
                                                            z2 = true;
                                                            z3 = true;
                                                            if (z2) {
                                                            }
                                                            if (objCreateInstance == null) {
                                                            }
                                                        } else {
                                                            if (i18 == -2) {
                                                                type2 = type;
                                                                i5 = i2 + 1;
                                                                cls2 = cls10;
                                                                obj5 = obj4;
                                                                map = map2;
                                                                parserConfig2 = parserConfig;
                                                                iArr4 = iArr3;
                                                                parseContext2 = context;
                                                                cls3 = cls11;
                                                                cls11 = cls3;
                                                                i3 = i4 + 1;
                                                                obj3 = obj5;
                                                                i2 = i5;
                                                                cls10 = cls2;
                                                                iArr2 = iArr4;
                                                                context = parseContext2;
                                                                config = parserConfig2;
                                                            }
                                                            z2 = false;
                                                            z3 = false;
                                                            if (z2) {
                                                            }
                                                            if (objCreateInstance == null) {
                                                            }
                                                        }
                                                    } else if (!jSONLexerBase.matchField(cArr)) {
                                                        cls4 = cls11;
                                                        i6 = i2;
                                                        cls5 = cls10;
                                                        objCreateInstance = obj4;
                                                        parserConfig3 = parserConfig;
                                                        type2 = type;
                                                        iArr4 = iArr3;
                                                        obj5 = objCreateInstance;
                                                        parserConfig2 = parserConfig3;
                                                        i5 = i6;
                                                        map = map2;
                                                        cls2 = cls5;
                                                        parseContext2 = context;
                                                        cls3 = cls4;
                                                        cls11 = cls3;
                                                        i3 = i4 + 1;
                                                        obj3 = obj5;
                                                        i2 = i5;
                                                        cls10 = cls2;
                                                        iArr2 = iArr4;
                                                        context = parseContext2;
                                                        config = parserConfig2;
                                                    }
                                                } else {
                                                    double dScanFieldDouble = jSONLexerBase.scanFieldDouble(cArr);
                                                    objTrim = (dScanFieldDouble == 0.0d && jSONLexerBase.matchStat == 5) ? null : Double.valueOf(dScanFieldDouble);
                                                    int i19 = jSONLexerBase.matchStat;
                                                    if (i19 > 0) {
                                                        z2 = true;
                                                        z3 = true;
                                                        if (z2) {
                                                        }
                                                        if (objCreateInstance == null) {
                                                        }
                                                    } else {
                                                        if (i19 == -2) {
                                                            type2 = type;
                                                            i5 = i2 + 1;
                                                            cls2 = cls10;
                                                            obj5 = obj4;
                                                            map = map2;
                                                            parserConfig2 = parserConfig;
                                                            iArr4 = iArr3;
                                                            parseContext2 = context;
                                                            cls3 = cls11;
                                                            cls11 = cls3;
                                                            i3 = i4 + 1;
                                                            obj3 = obj5;
                                                            i2 = i5;
                                                            cls10 = cls2;
                                                            iArr2 = iArr4;
                                                            context = parseContext2;
                                                            config = parserConfig2;
                                                        }
                                                        z2 = false;
                                                        z3 = false;
                                                        if (z2) {
                                                        }
                                                        if (objCreateInstance == null) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                float fScanFieldFloat = jSONLexerBase.scanFieldFloat(cArr);
                                                objTrim = (fScanFieldFloat == 0.0f && jSONLexerBase.matchStat == 5) ? null : Float.valueOf(fScanFieldFloat);
                                                int i20 = jSONLexerBase.matchStat;
                                                if (i20 > 0) {
                                                    z2 = true;
                                                    z3 = true;
                                                    if (z2) {
                                                    }
                                                    if (objCreateInstance == null) {
                                                    }
                                                } else {
                                                    if (i20 == -2) {
                                                        type2 = type;
                                                        i5 = i2 + 1;
                                                        cls2 = cls10;
                                                        obj5 = obj4;
                                                        map = map2;
                                                        parserConfig2 = parserConfig;
                                                        iArr4 = iArr3;
                                                        parseContext2 = context;
                                                        cls3 = cls11;
                                                        cls11 = cls3;
                                                        i3 = i4 + 1;
                                                        obj3 = obj5;
                                                        i2 = i5;
                                                        cls10 = cls2;
                                                        iArr2 = iArr4;
                                                        context = parseContext2;
                                                        config = parserConfig2;
                                                    }
                                                    z2 = false;
                                                    z3 = false;
                                                    if (z2) {
                                                    }
                                                    if (objCreateInstance == null) {
                                                    }
                                                }
                                            }
                                        } else {
                                            objTrim = jSONLexerBase.matchStat == 5 ? null : Boolean.valueOf(jSONLexerBase.scanFieldBoolean(cArr));
                                            int i21 = jSONLexerBase.matchStat;
                                            if (i21 > 0) {
                                                z2 = true;
                                                z3 = true;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            } else {
                                                if (i21 == -2) {
                                                    type2 = type;
                                                    i5 = i2 + 1;
                                                    cls2 = cls10;
                                                    obj5 = obj4;
                                                    map = map2;
                                                    parserConfig2 = parserConfig;
                                                    iArr4 = iArr3;
                                                    parseContext2 = context;
                                                    cls3 = cls11;
                                                    cls11 = cls3;
                                                    i3 = i4 + 1;
                                                    obj3 = obj5;
                                                    i2 = i5;
                                                    cls10 = cls2;
                                                    iArr2 = iArr4;
                                                    context = parseContext2;
                                                    config = parserConfig2;
                                                }
                                                z2 = false;
                                                z3 = false;
                                                if (z2) {
                                                }
                                                if (objCreateInstance == null) {
                                                }
                                            }
                                        }
                                    } else {
                                        int iScanFieldInt = jSONLexerBase.scanFieldInt(cArr);
                                        objTrim = (iScanFieldInt == 0 && jSONLexerBase.matchStat == 5) ? null : Integer.valueOf(iScanFieldInt);
                                        int i22 = jSONLexerBase.matchStat;
                                        if (i22 <= 0) {
                                        }
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                            i6 = i2;
                                            try {
                                                strScanSymbol = jSONLexerBase.scanSymbol(defaultJSONParser.symbolTable);
                                                if (strScanSymbol == null) {
                                                    cls5 = cls10;
                                                    try {
                                                        int i23 = jSONLexerBase.token();
                                                        cls4 = cls11;
                                                        if (i23 == 13) {
                                                            jSONLexerBase.nextToken(16);
                                                            objCreateInstance = obj4;
                                                            break;
                                                        }
                                                        if (i23 == 16 && jSONLexerBase.isEnabled(Feature.AllowArbitraryCommas)) {
                                                            objCreateInstance = obj4;
                                                            parserConfig3 = parserConfig;
                                                        }
                                                        type2 = type;
                                                        iArr4 = iArr3;
                                                        obj5 = objCreateInstance;
                                                        parserConfig2 = parserConfig3;
                                                        i5 = i6;
                                                        map = map2;
                                                        cls2 = cls5;
                                                        parseContext2 = context;
                                                        cls3 = cls4;
                                                        try {
                                                            cls11 = cls3;
                                                            i3 = i4 + 1;
                                                            obj3 = obj5;
                                                            i2 = i5;
                                                            cls10 = cls2;
                                                            iArr2 = iArr4;
                                                            context = parseContext2;
                                                            config = parserConfig2;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            objCreateInstance = obj5;
                                                            parseContext3 = parseContext2;
                                                            if (parseContext3 != null) {
                                                            }
                                                            defaultJSONParser.setContext(parseContext4);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        parseContext3 = context;
                                                        objCreateInstance = obj4;
                                                    }
                                                } else {
                                                    cls4 = cls11;
                                                    cls5 = cls10;
                                                }
                                                if ("$ref" == strScanSymbol && parseContext4 != null) {
                                                    jSONLexerBase.nextTokenWithColon(4);
                                                    int i24 = jSONLexerBase.token();
                                                    if (i24 == 4) {
                                                        String strStringVal3 = jSONLexerBase.stringVal();
                                                        if ("@".equals(strStringVal3)) {
                                                            obj7 = (T) parseContext4.object;
                                                        } else if ("..".equals(strStringVal3)) {
                                                            ParseContext parseContext5 = parseContext4.parent;
                                                            obj8 = parseContext5.object;
                                                            if (obj8 != null) {
                                                                obj7 = (T) obj8;
                                                            } else {
                                                                defaultJSONParser.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext5, strStringVal3));
                                                                defaultJSONParser.resolveStatus = 1;
                                                                obj7 = (T) obj4;
                                                            }
                                                        } else {
                                                            if ("$".equals(strStringVal3)) {
                                                                ParseContext parseContext6 = parseContext4;
                                                                while (true) {
                                                                    ParseContext parseContext7 = parseContext6.parent;
                                                                    if (parseContext7 == null) {
                                                                        break;
                                                                    }
                                                                    parseContext6 = parseContext7;
                                                                }
                                                                obj8 = parseContext6.object;
                                                                if (obj8 == null) {
                                                                    defaultJSONParser.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext6, strStringVal3));
                                                                    defaultJSONParser.resolveStatus = 1;
                                                                }
                                                                obj7 = (T) obj8;
                                                            } else {
                                                                if (strStringVal3.indexOf(92) > 0) {
                                                                    StringBuilder sb2 = new StringBuilder();
                                                                    int i25 = 0;
                                                                    while (i25 < strStringVal3.length()) {
                                                                        char cCharAt = strStringVal3.charAt(i25);
                                                                        if (cCharAt == '\\') {
                                                                            i25++;
                                                                            cCharAt = strStringVal3.charAt(i25);
                                                                        }
                                                                        sb2.append(cCharAt);
                                                                        i25++;
                                                                    }
                                                                    strStringVal3 = sb2.toString();
                                                                }
                                                                obj7 = (T) defaultJSONParser.resolveReference(strStringVal3);
                                                                if (obj7 == null) {
                                                                    defaultJSONParser.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext4, strStringVal3));
                                                                    defaultJSONParser.resolveStatus = 1;
                                                                }
                                                            }
                                                            obj7 = (T) obj4;
                                                        }
                                                        jSONLexerBase.nextToken(13);
                                                        if (jSONLexerBase.token() == 13) {
                                                            jSONLexerBase.nextToken(16);
                                                            defaultJSONParser.setContext(parseContext4, obj7, obj);
                                                            if (context != null) {
                                                                context.object = obj7;
                                                            }
                                                            defaultJSONParser.setContext(parseContext4);
                                                            return (T) obj7;
                                                        }
                                                        throw new JSONException("illegal ref");
                                                    }
                                                    throw new JSONException("illegal ref, " + JSONToken.name(i24));
                                                }
                                                if ((str == null || !str.equals(strScanSymbol)) && JSON.DEFAULT_TYPE_KEY != strScanSymbol) {
                                                    objCreateInstance = obj4;
                                                    parserConfig4 = parserConfig;
                                                } else {
                                                    jSONLexerBase.nextTokenWithColon(4);
                                                    if (jSONLexerBase.token() == 4) {
                                                        String strStringVal4 = jSONLexerBase.stringVal();
                                                        jSONLexerBase.nextToken(16);
                                                        if (!strStringVal4.equals(this.beanInfo.typeName) && !defaultJSONParser.isEnabled(Feature.IgnoreAutoType)) {
                                                            break;
                                                        }
                                                        objCreateInstance = obj4;
                                                        parserConfig3 = parserConfig;
                                                        try {
                                                            if (jSONLexerBase.token() == 13) {
                                                                jSONLexerBase.nextToken();
                                                                break;
                                                            }
                                                            type2 = type;
                                                            iArr4 = iArr3;
                                                            obj5 = objCreateInstance;
                                                            parserConfig2 = parserConfig3;
                                                            i5 = i6;
                                                            map = map2;
                                                            cls2 = cls5;
                                                            parseContext2 = context;
                                                            cls3 = cls4;
                                                            cls11 = cls3;
                                                            i3 = i4 + 1;
                                                            obj3 = obj5;
                                                            i2 = i5;
                                                            cls10 = cls2;
                                                            iArr2 = iArr4;
                                                            context = parseContext2;
                                                            config = parserConfig2;
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                        }
                                                    } else {
                                                        throw new JSONException("syntax error");
                                                    }
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                                objCreateInstance = obj4;
                                            }
                                            parseContext3 = context;
                                        } else {
                                            cls4 = cls11;
                                            i6 = i2;
                                            cls5 = cls10;
                                            objCreateInstance = obj4;
                                            parserConfig4 = parserConfig;
                                            strScanSymbol = null;
                                        }
                                        if (objCreateInstance == null || map2 != null) {
                                            parserConfig5 = parserConfig4;
                                            obj6 = objCreateInstance;
                                            map3 = map2;
                                            parseContext2 = context;
                                            iArr4 = iArr3;
                                        } else {
                                            try {
                                                objCreateInstance = createInstance(defaultJSONParser, type);
                                                if (objCreateInstance == null) {
                                                    parseContext = context;
                                                    try {
                                                        parserConfig5 = parserConfig4;
                                                        map2 = new HashMap(this.fieldDeserializers.length);
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        parseContext3 = parseContext;
                                                    }
                                                } else {
                                                    parseContext = context;
                                                    parserConfig5 = parserConfig4;
                                                }
                                                ParseContext context3 = defaultJSONParser.setContext(parseContext4, objCreateInstance, obj);
                                                iArr4 = iArr3 == null ? new int[(this.fieldDeserializers.length / 32) + 1] : iArr3;
                                                obj6 = objCreateInstance;
                                                map3 = map2;
                                                parseContext2 = context3;
                                            } catch (Throwable th12) {
                                                th = th12;
                                                parseContext = context;
                                                parseContext3 = parseContext;
                                                if (parseContext3 != null) {
                                                }
                                                defaultJSONParser.setContext(parseContext4);
                                                throw th;
                                            }
                                        }
                                        if (z2) {
                                            type2 = type;
                                            map4 = map3;
                                            i5 = i6;
                                            cls6 = cls4;
                                            obj5 = obj6;
                                            parserConfig2 = parserConfig5;
                                            cls2 = cls5;
                                            i7 = 13;
                                            if (!parseField(defaultJSONParser, strScanSymbol, obj6, type, map3 == null ? new HashMap(this.fieldDeserializers.length) : map3, iArr4)) {
                                                if (jSONLexerBase.token() == 13) {
                                                    jSONLexerBase.nextToken();
                                                    break;
                                                }
                                                cls3 = cls6;
                                                map = map4;
                                                cls11 = cls3;
                                                i3 = i4 + 1;
                                                obj3 = obj5;
                                                i2 = i5;
                                                cls10 = cls2;
                                                iArr2 = iArr4;
                                                context = parseContext2;
                                                config = parserConfig2;
                                            } else {
                                                if (jSONLexerBase.token() == 17) {
                                                    throw new JSONException("syntax error, unexpect token ':'");
                                                }
                                                if (jSONLexerBase.token() != 16) {
                                                }
                                            }
                                        } else {
                                            if (!z3) {
                                                type2 = type;
                                                try {
                                                    fieldDeserializer.parseField(defaultJSONParser, obj6, type2, map3);
                                                    map4 = map3;
                                                    obj5 = obj6;
                                                    i5 = i6;
                                                    parserConfig2 = parserConfig5;
                                                    cls2 = cls5;
                                                    cls6 = cls4;
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    objCreateInstance = obj6;
                                                    parseContext3 = parseContext2;
                                                    if (parseContext3 != null) {
                                                    }
                                                    defaultJSONParser.setContext(parseContext4);
                                                    throw th;
                                                }
                                            } else {
                                                type2 = type;
                                                if (obj6 == null) {
                                                    map3.put(fieldInfo.name, objTrim);
                                                } else if (objTrim == null) {
                                                    if (cls != Integer.TYPE && cls != Long.TYPE && cls != Float.TYPE && cls != Double.TYPE && cls != Boolean.TYPE) {
                                                        fieldDeserializer.setValue(obj6, objTrim);
                                                    }
                                                } else {
                                                    cls7 = cls4;
                                                    if (cls == cls7) {
                                                        int i26 = Feature.TrimStringFieldValue.mask;
                                                        if ((i & i26) != 0 || (this.beanInfo.parserFeatures & i26) != 0 || (fieldInfo.parserFeatures & i26) != 0) {
                                                            objTrim = ((String) objTrim).trim();
                                                        }
                                                    }
                                                    fieldDeserializer.setValue(obj6, objTrim);
                                                    if (iArr4 == null) {
                                                        int i27 = i4 / 32;
                                                        iArr4[i27] = (1 << (i4 % 32)) | iArr4[i27];
                                                    }
                                                    map4 = map3;
                                                    cls6 = cls7;
                                                    obj5 = obj6;
                                                    if (jSONLexerBase.matchStat != 4) {
                                                        break;
                                                    }
                                                    i5 = i6;
                                                    parserConfig2 = parserConfig5;
                                                    cls2 = cls5;
                                                }
                                                cls7 = cls4;
                                                if (iArr4 == null) {
                                                }
                                                map4 = map3;
                                                cls6 = cls7;
                                                obj5 = obj6;
                                                if (jSONLexerBase.matchStat != 4) {
                                                }
                                            }
                                            i7 = 13;
                                            if (jSONLexerBase.token() != 16) {
                                                cls3 = cls6;
                                                map = map4;
                                                cls11 = cls3;
                                                i3 = i4 + 1;
                                                obj3 = obj5;
                                                i2 = i5;
                                                cls10 = cls2;
                                                iArr2 = iArr4;
                                                context = parseContext2;
                                                config = parserConfig2;
                                            } else {
                                                if (jSONLexerBase.token() == i7) {
                                                    jSONLexerBase.nextToken(16);
                                                    break;
                                                }
                                                cls3 = cls6;
                                                if (jSONLexerBase.token() == 18 || jSONLexerBase.token() == 1) {
                                                    break;
                                                }
                                                map = map4;
                                                cls11 = cls3;
                                                i3 = i4 + 1;
                                                obj3 = obj5;
                                                i2 = i5;
                                                cls10 = cls2;
                                                iArr2 = iArr4;
                                                context = parseContext2;
                                                config = parserConfig2;
                                            }
                                        }
                                    }
                                    if (parseContext3 != null) {
                                        parseContext3.object = objCreateInstance;
                                    }
                                    defaultJSONParser.setContext(parseContext4);
                                    throw th;
                                }
                                obj4 = obj3;
                                parserConfig = config;
                                objTrim = null;
                                z2 = true;
                                z3 = false;
                                if (z2) {
                                }
                                if (objCreateInstance == null) {
                                }
                                if (parseContext3 != null) {
                                }
                                defaultJSONParser.setContext(parseContext4);
                                throw th;
                            }
                            obj4 = obj3;
                            map2 = map;
                            parserConfig = config;
                            objTrim = null;
                            z2 = false;
                            z3 = false;
                            if (z2) {
                            }
                            if (objCreateInstance == null) {
                            }
                            if (parseContext3 != null) {
                            }
                            defaultJSONParser.setContext(parseContext4);
                            throw th;
                        }
                    } else {
                        fieldInfo3 = fieldInfo2;
                    }
                    fieldInfo = fieldInfo3;
                }
                z = false;
                if (fieldDeserializer == null) {
                }
                objTrim = null;
                z2 = false;
                z3 = false;
                if (z2) {
                }
                if (objCreateInstance == null) {
                }
                if (parseContext3 != null) {
                }
                defaultJSONParser.setContext(parseContext4);
                throw th;
            }
            HashMap map5 = map4;
            context = parseContext2;
            if (obj5 == null) {
                try {
                    if (map5 == null) {
                        T t6 = (T) createInstance(defaultJSONParser, type);
                        if (context == null) {
                            context = defaultJSONParser.setContext(parseContext4, t6, obj);
                        }
                        if (context != null) {
                            context.object = t6;
                        }
                        defaultJSONParser.setContext(parseContext4);
                        return t6;
                    }
                    JavaBeanInfo javaBeanInfo2 = this.beanInfo;
                    String[] strArr = javaBeanInfo2.creatorConstructorParameters;
                    if (strArr != null) {
                        objArr = new Object[strArr.length];
                        int i28 = 0;
                        while (i28 < strArr.length) {
                            Object objRemove = map5.remove(strArr[i28]);
                            if (objRemove == null) {
                                JavaBeanInfo javaBeanInfo3 = this.beanInfo;
                                Type type3 = javaBeanInfo3.creatorConstructorParameterTypes[i28];
                                FieldInfo fieldInfo4 = javaBeanInfo3.fields[i28];
                                if (type3 == Byte.TYPE) {
                                    objRemove = (byte) 0;
                                } else if (type3 == Short.TYPE) {
                                    objRemove = (short) 0;
                                } else if (type3 == Integer.TYPE) {
                                    objRemove = 0;
                                } else if (type3 == Long.TYPE) {
                                    objRemove = 0L;
                                } else if (type3 == Float.TYPE) {
                                    objRemove = Float.valueOf(0.0f);
                                } else if (type3 == Double.TYPE) {
                                    objRemove = Double.valueOf(0.0d);
                                } else if (type3 == Boolean.TYPE) {
                                    objRemove = Boolean.FALSE;
                                } else {
                                    cls9 = cls6;
                                    if (type3 == cls9 && (fieldInfo4.parserFeatures & Feature.InitStringFieldAsEmpty.mask) != 0) {
                                        objRemove = "";
                                    }
                                }
                                cls9 = cls6;
                            } else {
                                cls9 = cls6;
                                Type[] typeArr = this.beanInfo.creatorConstructorParameterTypes;
                                if (typeArr != null && i28 < typeArr.length) {
                                    Type type4 = typeArr[i28];
                                    if (type4 instanceof Class) {
                                        Class cls14 = (Class) type4;
                                        if (!cls14.isInstance(objRemove) && (objRemove instanceof List)) {
                                            List list = (List) objRemove;
                                            if (list.size() == 1 && cls14.isInstance(list.get(0))) {
                                                objRemove = list.get(0);
                                            }
                                        }
                                    }
                                }
                                objArr[i28] = objRemove;
                                i28++;
                                cls6 = cls9;
                            }
                            objArr[i28] = objRemove;
                            i28++;
                            cls6 = cls9;
                        }
                        cls8 = cls6;
                    } else {
                        cls8 = cls6;
                        FieldInfo[] fieldInfoArr4 = javaBeanInfo2.fields;
                        int length = fieldInfoArr4.length;
                        Object[] objArr2 = new Object[length];
                        for (int i29 = 0; i29 < length; i29++) {
                            FieldInfo fieldInfo5 = fieldInfoArr4[i29];
                            Object objValueOf = map5.get(fieldInfo5.name);
                            if (objValueOf == null) {
                                Type type5 = fieldInfo5.fieldType;
                                if (type5 == Byte.TYPE) {
                                    objValueOf = (byte) 0;
                                } else if (type5 == Short.TYPE) {
                                    objValueOf = (short) 0;
                                } else if (type5 == Integer.TYPE) {
                                    objValueOf = 0;
                                } else if (type5 == Long.TYPE) {
                                    objValueOf = 0L;
                                } else if (type5 == Float.TYPE) {
                                    objValueOf = Float.valueOf(0.0f);
                                } else if (type5 == Double.TYPE) {
                                    objValueOf = Double.valueOf(0.0d);
                                } else if (type5 == Boolean.TYPE) {
                                    objValueOf = Boolean.FALSE;
                                } else if (type5 == cls8 && (fieldInfo5.parserFeatures & Feature.InitStringFieldAsEmpty.mask) != 0) {
                                    objValueOf = "";
                                }
                            }
                            objArr2[i29] = objValueOf;
                        }
                        objArr = objArr2;
                    }
                    JavaBeanInfo javaBeanInfo4 = this.beanInfo;
                    if (javaBeanInfo4.creatorConstructor != null) {
                        if (javaBeanInfo4.f12932kotlin) {
                            int i30 = 0;
                            while (true) {
                                if (i30 >= objArr.length) {
                                    break;
                                }
                                if (objArr[i30] != null || (fieldInfoArr2 = this.beanInfo.fields) == null || i30 >= fieldInfoArr2.length) {
                                    i30++;
                                } else {
                                    z4 = fieldInfoArr2[i30].fieldClass == cls8;
                                }
                            }
                            if (!z4) {
                                try {
                                    Constructor<?> constructor = this.beanInfo.kotlinDefaultConstructor;
                                    if (constructor != null) {
                                        objInvoke = (T) constructor.newInstance(new Object[0]);
                                        for (int i31 = 0; i31 < objArr.length; i31++) {
                                            try {
                                                try {
                                                    Object obj9 = objArr[i31];
                                                    if (obj9 != null && (fieldInfoArr = this.beanInfo.fields) != null && i31 < fieldInfoArr.length) {
                                                        fieldInfoArr[i31].set(objInvoke, obj9);
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    objCreateInstance = objInvoke;
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                throw new JSONException("create instance error, " + strArr + ", " + this.beanInfo.creatorConstructor.toGenericString(), e);
                                            }
                                        }
                                    } else {
                                        objInvoke = (T) this.beanInfo.creatorConstructor.newInstance(objArr);
                                    }
                                    if (strArr != null) {
                                        for (Map.Entry<String, Object> entry : map5.entrySet()) {
                                            FieldDeserializer fieldDeserializer2 = getFieldDeserializer(entry.getKey());
                                            if (fieldDeserializer2 != null) {
                                                fieldDeserializer2.setValue(objInvoke, entry.getValue());
                                            }
                                        }
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            }
                        } else if (!z4) {
                        }
                    } else {
                        Method method = javaBeanInfo4.factoryMethod;
                        if (method != null) {
                            try {
                                objInvoke = method.invoke(null, objArr);
                            } catch (Exception e4) {
                                throw new JSONException("create factory method error, " + this.beanInfo.factoryMethod.toString(), e4);
                            }
                        } else {
                            objInvoke = obj5;
                        }
                    }
                    if (context != null) {
                        context.object = objInvoke;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    parseContext3 = context;
                    objCreateInstance = obj5;
                }
            } else {
                objInvoke = (T) obj5;
            }
            Method method2 = this.beanInfo.buildMethod;
            if (method2 == null) {
                if (context != null) {
                    context.object = objInvoke;
                }
                defaultJSONParser.setContext(parseContext4);
                return (T) objInvoke;
            }
            try {
                T t7 = (T) method2.invoke(objInvoke, new Object[0]);
                if (context != null) {
                    context.object = objInvoke;
                }
                defaultJSONParser.setContext(parseContext4);
                return t7;
            } catch (Exception e5) {
                throw new JSONException("build object error", e5);
            }
        }
        return (T) defaultJSONParser.parse();
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo) {
        ParserConfig.AutoTypeCheckHandler autoTypeCheckHandlerNewInstance;
        this.clazz = javaBeanInfo.clazz;
        this.beanInfo = javaBeanInfo;
        JSONType jSONType = javaBeanInfo.jsonType;
        HashMap map = null;
        if (jSONType == null || jSONType.autoTypeCheckHandler() == ParserConfig.AutoTypeCheckHandler.class) {
            autoTypeCheckHandlerNewInstance = null;
        } else {
            try {
                autoTypeCheckHandlerNewInstance = javaBeanInfo.jsonType.autoTypeCheckHandler().newInstance();
            } catch (Exception unused) {
                autoTypeCheckHandlerNewInstance = null;
            }
        }
        this.autoTypeCheckHandler = autoTypeCheckHandlerNewInstance;
        FieldInfo[] fieldInfoArr = javaBeanInfo.sortedFields;
        this.sortedFieldDeserializers = new FieldDeserializer[fieldInfoArr.length];
        int length = fieldInfoArr.length;
        for (int i = 0; i < length; i++) {
            FieldInfo fieldInfo = javaBeanInfo.sortedFields[i];
            FieldDeserializer fieldDeserializerCreateFieldDeserializer = parserConfig.createFieldDeserializer(parserConfig, javaBeanInfo, fieldInfo);
            this.sortedFieldDeserializers[i] = fieldDeserializerCreateFieldDeserializer;
            if (length > 128) {
                if (this.fieldDeserializerMap == null) {
                    this.fieldDeserializerMap = new HashMap();
                }
                this.fieldDeserializerMap.put(fieldInfo.name, fieldDeserializerCreateFieldDeserializer);
            }
            for (String str : fieldInfo.alternateNames) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str, fieldDeserializerCreateFieldDeserializer);
            }
        }
        this.alterNameFieldDeserializers = map;
        FieldInfo[] fieldInfoArr2 = javaBeanInfo.fields;
        this.fieldDeserializers = new FieldDeserializer[fieldInfoArr2.length];
        int length2 = fieldInfoArr2.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.fieldDeserializers[i2] = getFieldDeserializer(javaBeanInfo.fields[i2].name);
        }
    }

    public FieldDeserializer getFieldDeserializer(long j) {
        int i = 0;
        if (this.hashArray == null) {
            long[] jArr = new long[this.sortedFieldDeserializers.length];
            int i2 = 0;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                if (i2 >= fieldDeserializerArr.length) {
                    break;
                }
                jArr[i2] = TypeUtils.fnv1a_64(fieldDeserializerArr[i2].fieldInfo.name);
                i2++;
            }
            Arrays.sort(jArr);
            this.hashArray = jArr;
        }
        int iBinarySearch = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            while (true) {
                FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                if (i >= fieldDeserializerArr2.length) {
                    break;
                }
                int iBinarySearch2 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(fieldDeserializerArr2[i].fieldInfo.name));
                if (iBinarySearch2 >= 0) {
                    sArr[iBinarySearch2] = (short) i;
                }
                i++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch];
        if (s != -1) {
            return this.sortedFieldDeserializers[s];
        }
        return null;
    }

    public Object createInstance(Map<String, Object> map, ParserConfig parserConfig) throws IllegalAccessException {
        Object objInvoke;
        boolean z;
        Constructor<?> constructor;
        FieldInfo[] fieldInfoArr;
        Integer num;
        Object objCast;
        float f;
        double d;
        JavaBeanInfo javaBeanInfo = this.beanInfo;
        if (javaBeanInfo.creatorConstructor == null && javaBeanInfo.factoryMethod == null) {
            Object objCreateInstance = createInstance((DefaultJSONParser) null, this.clazz);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                FieldDeserializer fieldDeserializerSmartMatch = smartMatch(key);
                if (fieldDeserializerSmartMatch != null) {
                    FieldInfo fieldInfo = fieldDeserializerSmartMatch.fieldInfo;
                    Field field = fieldInfo.field;
                    Type type = fieldInfo.fieldType;
                    Class<?> cls = fieldInfo.fieldClass;
                    JSONField annotation = fieldInfo.getAnnotation();
                    if (fieldInfo.declaringClass != null && (!cls.isInstance(value) || (annotation != null && annotation.deserializeUsing() != Void.class))) {
                        fieldDeserializerSmartMatch.parseField(new DefaultJSONParser(JSON.toJSONString(value)), objCreateInstance, type, null);
                    } else {
                        if (field != null && fieldInfo.method == null) {
                            Class<?> type2 = field.getType();
                            if (type2 == Boolean.TYPE) {
                                if (value == Boolean.FALSE) {
                                    field.setBoolean(objCreateInstance, false);
                                } else if (value == Boolean.TRUE) {
                                    field.setBoolean(objCreateInstance, true);
                                }
                            } else if (type2 == Integer.TYPE) {
                                if (value instanceof Number) {
                                    field.setInt(objCreateInstance, ((Number) value).intValue());
                                }
                            } else if (type2 == Long.TYPE) {
                                if (value instanceof Number) {
                                    field.setLong(objCreateInstance, ((Number) value).longValue());
                                }
                            } else if (type2 == Float.TYPE) {
                                if (value instanceof Number) {
                                    field.setFloat(objCreateInstance, ((Number) value).floatValue());
                                } else if (value instanceof String) {
                                    String str = (String) value;
                                    if (str.length() <= 10) {
                                        f = TypeUtils.parseFloat(str);
                                    } else {
                                        f = Float.parseFloat(str);
                                    }
                                    field.setFloat(objCreateInstance, f);
                                }
                            } else if (type2 == Double.TYPE) {
                                if (value instanceof Number) {
                                    field.setDouble(objCreateInstance, ((Number) value).doubleValue());
                                } else if (value instanceof String) {
                                    String str2 = (String) value;
                                    if (str2.length() <= 10) {
                                        d = TypeUtils.parseDouble(str2);
                                    } else {
                                        d = Double.parseDouble(str2);
                                    }
                                    field.setDouble(objCreateInstance, d);
                                }
                            } else if (value != null && type == value.getClass()) {
                                field.set(objCreateInstance, value);
                            }
                        }
                        String str3 = fieldInfo.format;
                        if (str3 != null && type == Date.class) {
                            objCast = TypeUtils.castToDate(value, str3);
                        } else if (str3 != null && (type instanceof Class) && ((Class) type).getName().equals("java.time.LocalDateTime")) {
                            objCast = Jdk8DateCodec.castToLocalDateTime(value, str3);
                        } else if (type instanceof ParameterizedType) {
                            objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                        } else {
                            objCast = TypeUtils.cast(value, type, parserConfig);
                        }
                        fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                    }
                }
            }
            Method method = this.beanInfo.buildMethod;
            if (method == null) {
                return objCreateInstance;
            }
            try {
                return method.invoke(objCreateInstance, new Object[0]);
            } catch (Exception e) {
                throw new JSONException("build object error", e);
            }
        }
        FieldInfo[] fieldInfoArr2 = javaBeanInfo.fields;
        int length = fieldInfoArr2.length;
        Object[] objArr = new Object[length];
        HashMap map2 = null;
        for (int i = 0; i < length; i++) {
            FieldInfo fieldInfo2 = fieldInfoArr2[i];
            Object objValueOf = map.get(fieldInfo2.name);
            if (objValueOf == null) {
                Class<?> cls2 = fieldInfo2.fieldClass;
                if (cls2 == Integer.TYPE) {
                    objValueOf = 0;
                } else if (cls2 == Long.TYPE) {
                    objValueOf = 0L;
                } else if (cls2 == Short.TYPE) {
                    objValueOf = (short) 0;
                } else if (cls2 == Byte.TYPE) {
                    objValueOf = (byte) 0;
                } else if (cls2 == Float.TYPE) {
                    objValueOf = Float.valueOf(0.0f);
                } else if (cls2 == Double.TYPE) {
                    objValueOf = Double.valueOf(0.0d);
                } else if (cls2 == Character.TYPE) {
                    objValueOf = '0';
                } else if (cls2 == Boolean.TYPE) {
                    objValueOf = Boolean.FALSE;
                }
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put(fieldInfo2.name, Integer.valueOf(i));
            }
            objArr[i] = objValueOf;
        }
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                String key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                FieldDeserializer fieldDeserializerSmartMatch2 = smartMatch(key2);
                if (fieldDeserializerSmartMatch2 != null && (num = (Integer) map2.get(fieldDeserializerSmartMatch2.fieldInfo.name)) != null) {
                    objArr[num.intValue()] = value2;
                }
            }
        }
        JavaBeanInfo javaBeanInfo2 = this.beanInfo;
        if (javaBeanInfo2.creatorConstructor != null) {
            if (javaBeanInfo2.f12932kotlin) {
                z = false;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = objArr[i2];
                    if (obj == null) {
                        FieldInfo[] fieldInfoArr3 = this.beanInfo.fields;
                        if (fieldInfoArr3 != null && i2 < fieldInfoArr3.length && fieldInfoArr3[i2].fieldClass == String.class) {
                            z = true;
                        }
                    } else {
                        Class<?> cls3 = obj.getClass();
                        Class<?> cls4 = this.beanInfo.fields[i2].fieldClass;
                        if (cls3 != cls4) {
                            objArr[i2] = TypeUtils.cast(obj, (Class) cls4, parserConfig);
                        }
                    }
                }
            } else {
                z = false;
            }
            if (z && (constructor = this.beanInfo.kotlinDefaultConstructor) != null) {
                try {
                    Object objNewInstance = constructor.newInstance(new Object[0]);
                    for (int i3 = 0; i3 < length; i3++) {
                        Object obj2 = objArr[i3];
                        if (obj2 != null && (fieldInfoArr = this.beanInfo.fields) != null && i3 < fieldInfoArr.length) {
                            fieldInfoArr[i3].set(objNewInstance, obj2);
                        }
                    }
                    return objNewInstance;
                } catch (Exception e2) {
                    StringBuilder sbA = ko4.a("create instance error, ");
                    sbA.append(this.beanInfo.creatorConstructor.toGenericString());
                    throw new JSONException(sbA.toString(), e2);
                }
            }
            try {
                objInvoke = this.beanInfo.creatorConstructor.newInstance(objArr);
            } catch (Exception e3) {
                StringBuilder sbA2 = ko4.a("create instance error, ");
                sbA2.append(this.beanInfo.creatorConstructor.toGenericString());
                throw new JSONException(sbA2.toString(), e3);
            }
        } else {
            Method method2 = javaBeanInfo2.factoryMethod;
            if (method2 == null) {
                return null;
            }
            try {
                objInvoke = method2.invoke(null, objArr);
            } catch (Exception e4) {
                StringBuilder sbA3 = ko4.a("create factory method error, ");
                sbA3.append(this.beanInfo.factoryMethod.toString());
                throw new JSONException(sbA3.toString(), e4);
            }
        }
        return objInvoke;
    }
}
