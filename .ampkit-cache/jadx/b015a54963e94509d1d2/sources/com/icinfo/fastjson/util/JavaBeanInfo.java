package com.icinfo.fastjson.util;

import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.PropertyNamingStrategy;
import com.icinfo.fastjson.annotation.JSONCreator;
import com.icinfo.fastjson.annotation.JSONField;
import com.icinfo.fastjson.annotation.JSONPOJOBuilder;
import com.icinfo.fastjson.annotation.JSONType;
import com.icinfo.fastjson.parser.Feature;
import com.icinfo.fastjson.serializer.SerializerFeature;
import defpackage.ko4;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;

    /* JADX INFO: renamed from: kotlin, reason: collision with root package name */
    public boolean f12932kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType jSONType, List<FieldInfo> list) {
        JSONField jSONField;
        this.clazz = cls;
        this.builderClass = cls2;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
        this.buildMethod = method2;
        this.jsonType = jSONType;
        if (jSONType != null) {
            String strTypeName = jSONType.typeName();
            String strTypeKey = jSONType.typeKey();
            this.typeKey = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.typeName = strTypeName;
            } else {
                this.typeName = cls.getName();
            }
            String[] strArrOrders = jSONType.orders();
            this.orders = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            this.orders = null;
        }
        int size = list.size();
        FieldInfo[] fieldInfoArr = new FieldInfo[size];
        this.fields = fieldInfoArr;
        list.toArray(fieldInfoArr);
        FieldInfo[] fieldInfoArr2 = new FieldInfo[size];
        boolean z = false;
        if (this.orders != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (int i = 0; i < size; i++) {
                FieldInfo fieldInfo = fieldInfoArr[i];
                linkedHashMap.put(fieldInfo.name, fieldInfo);
            }
            int i2 = 0;
            for (String str : this.orders) {
                FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
                if (fieldInfo2 != null) {
                    fieldInfoArr2[i2] = fieldInfo2;
                    linkedHashMap.remove(str);
                    i2++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                fieldInfoArr2[i2] = (FieldInfo) it.next();
                i2++;
            }
        } else {
            System.arraycopy(fieldInfoArr, 0, fieldInfoArr2, 0, size);
            Arrays.sort(fieldInfoArr2);
        }
        this.sortedFields = Arrays.equals(this.fields, fieldInfoArr2) ? this.fields : fieldInfoArr2;
        if (constructor != null) {
            this.defaultConstructorParameterSize = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.defaultConstructorParameterSize = method.getParameterTypes().length;
        } else {
            this.defaultConstructorParameterSize = 0;
        }
        if (constructor2 != null) {
            this.creatorConstructorParameterTypes = constructor2.getParameterTypes();
            boolean zIsKotlin = TypeUtils.isKotlin(cls);
            this.f12932kotlin = zIsKotlin;
            if (!zIsKotlin) {
                if (this.creatorConstructorParameterTypes.length == this.fields.length) {
                    int i3 = 0;
                    while (true) {
                        Type[] typeArr = this.creatorConstructorParameterTypes;
                        if (i3 >= typeArr.length) {
                            z = true;
                            break;
                        } else if (typeArr[i3] != this.fields[i3].fieldClass) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                if (z) {
                    return;
                }
                this.creatorConstructorParameters = ASMUtils.lookupParameterNames(constructor2);
                return;
            }
            this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
            try {
                this.kotlinDefaultConstructor = cls.getConstructor(new Class[0]);
            } catch (Throwable unused) {
            }
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2);
            for (int i4 = 0; i4 < this.creatorConstructorParameters.length && i4 < parameterAnnotations.length; i4++) {
                Annotation[] annotationArr = parameterAnnotations[i4];
                int length = annotationArr.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        jSONField = null;
                        break;
                    }
                    Annotation annotation = annotationArr[i5];
                    if (annotation instanceof JSONField) {
                        jSONField = (JSONField) annotation;
                        break;
                    }
                    i5++;
                }
                if (jSONField != null) {
                    String strName = jSONField.name();
                    if (strName.length() > 0) {
                        this.creatorConstructorParameters[i4] = strName;
                    }
                }
            }
        }
    }

    public static boolean add(List<FieldInfo> list, FieldInfo fieldInfo) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo fieldInfo2 = list.get(size);
            if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                if (fieldInfo2.fieldClass.isAssignableFrom(fieldInfo.fieldClass)) {
                    list.set(size, fieldInfo);
                    return true;
                }
                if (fieldInfo2.compareTo(fieldInfo) >= 0) {
                    return false;
                }
                list.set(size, fieldInfo);
                return true;
            }
        }
        list.add(fieldInfo);
        return true;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy) {
        return build(cls, type, propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, false);
    }

    private static Map<TypeVariable, Type> buildGenericInfo(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = null;
        if (superclass == null) {
            return null;
        }
        while (true) {
            Class<? super Object> cls2 = superclass;
            Class<?> cls3 = cls;
            cls = cls2;
            if (cls == null || cls == Object.class) {
                break;
            }
            if (cls3.getGenericSuperclass() instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) cls3.getGenericSuperclass()).getActualTypeArguments();
                TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    if (map.containsKey(actualTypeArguments[i])) {
                        map.put(typeParameters[i], map.get(actualTypeArguments[i]));
                    } else {
                        map.put(typeParameters[i], actualTypeArguments[i]);
                    }
                }
            }
            superclass = cls.getSuperclass();
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void computeFields(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, List<FieldInfo> list, Field[] fieldArr) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls);
        int length = fieldArr.length;
        int i6 = 0;
        while (i6 < length) {
            Field field = fieldArr[i6];
            int modifiers = field.getModifiers();
            if ((modifiers & 8) != 0) {
                i4 = i6;
                i5 = length;
            } else {
                boolean z = true;
                if ((modifiers & 16) != 0) {
                    Class<?> type2 = field.getType();
                    if (Map.class.isAssignableFrom(type2) || Collection.class.isAssignableFrom(type2) || AtomicLong.class.equals(type2) || AtomicInteger.class.equals(type2) || AtomicBoolean.class.equals(type2)) {
                        Iterator<FieldInfo> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            } else if (it.next().name.equals(field.getName())) {
                                break;
                            }
                        }
                        if (!z) {
                            String name = field.getName();
                            JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                            if (jSONField != null) {
                                if (jSONField.deserialize()) {
                                    int iOrdinal = jSONField.ordinal();
                                    int iOf = SerializerFeature.of(jSONField.serialzeFeatures());
                                    int iOf2 = Feature.of(jSONField.parseFeatures());
                                    if (jSONField.name().length() != 0) {
                                        name = jSONField.name();
                                    }
                                    i = iOrdinal;
                                    i2 = iOf;
                                    i3 = iOf2;
                                }
                                i4 = i6;
                                i5 = length;
                            } else {
                                i = 0;
                                i2 = 0;
                                i3 = 0;
                            }
                            if (propertyNamingStrategy != null) {
                                name = propertyNamingStrategy.translate(name);
                            }
                            i4 = i6;
                            i5 = length;
                            add(list, new FieldInfo(name, null, field, cls, type, i, i2, i3, null, jSONField, null, mapBuildGenericInfo));
                        }
                    }
                }
            }
            i6 = i4 + 1;
            length = i5;
        }
    }

    public static Class<?> getBuilderClass(JSONType jSONType) {
        return getBuilderClass(null, jSONType);
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] constructorArr) {
        boolean z;
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                if (constructor != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor3);
            if (parameterAnnotations.length != 0) {
                int length = parameterAnnotations.length;
                int i = 0;
                while (true) {
                    z = true;
                    if (i >= length) {
                        break;
                    }
                    Annotation[] annotationArr = parameterAnnotations[i];
                    int length2 = annotationArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            z = false;
                            break;
                        }
                        if (annotationArr[i2] instanceof JSONField) {
                            break;
                        }
                        i2++;
                    }
                    if (!z) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    continue;
                } else {
                    if (constructor != null) {
                        throw new JSONException("multi-JSONCreator");
                    }
                    constructor = constructor3;
                }
            }
        }
        return constructor;
    }

    public static Constructor<?> getDefaultConstructor(Class<?> cls, Constructor<?>[] constructorArr) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        int length = constructorArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor2 = constructorArr[i];
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor != null || !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) {
            return constructor;
        }
        for (Constructor<?> constructor3 : constructorArr) {
            Class<?>[] parameterTypes = constructor3.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                return constructor3;
            }
        }
        return constructor;
    }

    private static Method getFactoryMethod(Class<?> cls, Method[] methodArr, boolean z) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((JSONCreator) TypeUtils.getAnnotation(method2, JSONCreator.class)) != null) {
                if (method != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                method = method2;
            }
        }
        if (method != null || !z) {
            return method;
        }
        for (Method method3 : methodArr) {
            if (TypeUtils.isJacksonCreator(method3)) {
                return method3;
            }
        }
        return method;
    }

    private static FieldInfo getField(List<FieldInfo> list, String str) {
        for (FieldInfo fieldInfo : list) {
            if (fieldInfo.name.equals(str)) {
                return fieldInfo;
            }
            Field field = fieldInfo.field;
            if (field != null && fieldInfo.getAnnotation() != null && field.getName().equals(str)) {
                return fieldInfo;
            }
        }
        return null;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2) {
        return build(cls, type, propertyNamingStrategy, z, z2, false);
    }

    public static Class<?> getBuilderClass(Class<?> cls, JSONType jSONType) {
        Class<?> clsBuilder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (jSONType == null || (clsBuilder = jSONType.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0810 A[PHI: r6 r22 r23
      0x0810: PHI (r6v7 int) = (r6v6 int), (r6v11 int) binds: [B:350:0x07bf, B:355:0x07e4] A[DONT_GENERATE, DONT_INLINE]
      0x0810: PHI (r22v7 int) = (r22v6 int), (r22v12 int) binds: [B:350:0x07bf, B:355:0x07e4] A[DONT_GENERATE, DONT_INLINE]
      0x0810: PHI (r23v12 int) = (r23v11 int), (r23v15 int) binds: [B:350:0x07bf, B:355:0x07e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x096a  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x09ef  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0a04  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2, boolean z3) {
        Constructor<?> defaultConstructor;
        Constructor<?> constructor;
        Class<String> cls2;
        Class<Collection> cls3;
        ArrayList arrayList;
        Method[] methodArr;
        Field[] fieldArr;
        Class cls4;
        Constructor<?> constructor2;
        PropertyNamingStrategy propertyNamingStrategy2;
        String str;
        Class cls5;
        Class<?> cls6;
        Field[] fieldArr2;
        JSONType jSONType;
        ArrayList arrayList2;
        char c2;
        String str2;
        int i;
        String propertyNameByMethodName;
        Field[] fieldArr3;
        Field field;
        Field[] fieldArr4;
        Class cls7;
        Class<Collection> cls8;
        String str3;
        int i2;
        int i3;
        Method[] methodArr2;
        Class cls9;
        int i4;
        int i5;
        Method[] methodArr3;
        Class<?> cls10;
        Class<String> cls11;
        Class cls12;
        Method[] methodArr4;
        ArrayList arrayList3;
        Class<?> cls13;
        Field[] fieldArr5;
        String propertyNameByMethodName2;
        Field field2;
        Field field3;
        Method[] methodArr5;
        String str4;
        Class cls14;
        Field[] fieldArr6;
        JSONField jSONField;
        int i6;
        int i7;
        PropertyNamingStrategy propertyNamingStrategy3;
        Class<?> cls15;
        PropertyNamingStrategy propertyNamingStrategy4;
        Field[] fieldArr7;
        PropertyNamingStrategy propertyNamingStrategy5;
        int i8;
        int i9;
        Method[] methodArr6;
        String str5;
        Class<JSONPOJOBuilder> cls16;
        String str6;
        Class cls17;
        Class<?> cls18;
        Field[] fieldArr8;
        int i10;
        JSONType jSONType2;
        ArrayList arrayList4;
        int i11;
        int i12;
        int i13;
        String str7;
        StringBuilder sb;
        String str8;
        String str9;
        char cCharAt;
        Constructor<?> creatorConstructor;
        Class<String> cls19;
        Class<?> cls20;
        Method[] methodArr7;
        Class<String> cls21;
        Class<?> cls22;
        Class<Collection> cls23;
        String[] strArr;
        Constructor<?>[] constructorArr;
        String[] strArrLookupParameterNames;
        String[] strArrLookupParameterNames2;
        Class<Collection> cls24;
        JSONField jSONField2;
        Field[] fieldArr9;
        Class cls25;
        int iOrdinal;
        int iOf;
        int iOf2;
        JSONField jSONField3;
        String strName;
        int i14;
        int i15;
        int iOf3;
        Class<String> cls26;
        JSONField jSONField4;
        Field field4;
        String strName2;
        int iOrdinal2;
        int iOf4;
        int iOf5;
        Field field5;
        Field field6;
        String[] strArr2;
        Constructor<?> creatorConstructor2;
        PropertyNamingStrategy propertyNamingStrategyNaming;
        Class<?> cls27 = cls;
        boolean z4 = z3;
        JSONType jSONType3 = (JSONType) TypeUtils.getAnnotation(cls27, JSONType.class);
        PropertyNamingStrategy propertyNamingStrategy6 = (jSONType3 == null || (propertyNamingStrategyNaming = jSONType3.naming()) == null || propertyNamingStrategyNaming == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : propertyNamingStrategyNaming;
        Class<?> builderClass = getBuilderClass(cls27, jSONType3);
        Field[] declaredFields = cls.getDeclaredFields();
        Method[] methods = cls.getMethods();
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls);
        boolean zIsKotlin = TypeUtils.isKotlin(cls);
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (!zIsKotlin || declaredConstructors.length == 1) {
            if (builderClass == null) {
                defaultConstructor = getDefaultConstructor(cls27, declaredConstructors);
            } else {
                defaultConstructor = getDefaultConstructor(builderClass, builderClass.getDeclaredConstructors());
            }
            constructor = defaultConstructor;
        } else {
            constructor = null;
        }
        Method method = null;
        Method factoryMethod = null;
        ArrayList arrayList5 = new ArrayList();
        if (z) {
            for (Class<?> superclass = cls27; superclass != null; superclass = superclass.getSuperclass()) {
                computeFields(cls27, type, propertyNamingStrategy6, arrayList5, superclass.getDeclaredFields());
            }
            if (constructor != null) {
                TypeUtils.setAccessible(constructor);
            }
            return new JavaBeanInfo(cls, builderClass, constructor, null, null, null, jSONType3, arrayList5);
        }
        boolean z5 = cls.isInterface() || Modifier.isAbstract(cls.getModifiers());
        Class<Collection> cls28 = Collection.class;
        Class<String> cls29 = String.class;
        Class<?> cls30 = Object.class;
        PropertyNamingStrategy propertyNamingStrategy7 = propertyNamingStrategy6;
        Class cls31 = JSONField.class;
        if ((constructor == null && builderClass == null) || z5) {
            Type mixInAnnotations = JSON.getMixInAnnotations(cls);
            if (!(mixInAnnotations instanceof Class) || (creatorConstructor2 = getCreatorConstructor(((Class) mixInAnnotations).getConstructors())) == null) {
                creatorConstructor = null;
                if (creatorConstructor == null) {
                    creatorConstructor = getCreatorConstructor(declaredConstructors);
                }
                constructor2 = creatorConstructor;
                if (constructor2 == null && !z5) {
                    TypeUtils.setAccessible(constructor2);
                    Class<?>[] parameterTypes = constructor2.getParameterTypes();
                    if (parameterTypes.length > 0) {
                        Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2);
                        String[] strArrLookupParameterNames3 = null;
                        int i16 = 0;
                        while (i16 < parameterTypes.length && i16 < parameterAnnotations.length) {
                            Annotation[] annotationArr = parameterAnnotations[i16];
                            int length = annotationArr.length;
                            int i17 = 0;
                            while (true) {
                                cls26 = cls29;
                                if (i17 >= length) {
                                    jSONField4 = null;
                                    break;
                                }
                                Annotation annotation = annotationArr[i17];
                                Annotation[] annotationArr2 = annotationArr;
                                if (annotation instanceof JSONField) {
                                    jSONField4 = (JSONField) annotation;
                                    break;
                                }
                                i17++;
                                annotationArr = annotationArr2;
                                cls29 = cls26;
                            }
                            Class<?> cls32 = parameterTypes[i16];
                            Type type2 = constructor2.getGenericParameterTypes()[i16];
                            if (jSONField4 != null) {
                                field4 = TypeUtils.getField(cls27, jSONField4.name(), declaredFields);
                                iOrdinal2 = jSONField4.ordinal();
                                iOf4 = SerializerFeature.of(jSONField4.serialzeFeatures());
                                iOf5 = Feature.of(jSONField4.parseFeatures());
                                strName2 = jSONField4.name();
                            } else {
                                field4 = null;
                                strName2 = null;
                                iOrdinal2 = 0;
                                iOf4 = 0;
                                iOf5 = 0;
                            }
                            if (strName2 == null || strName2.length() == 0) {
                                if (strArrLookupParameterNames3 == null) {
                                    strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor2);
                                }
                                strName2 = strArrLookupParameterNames3[i16];
                            }
                            if (field4 == null) {
                                if (strArrLookupParameterNames3 == null) {
                                    if (zIsKotlin) {
                                        strArrLookupParameterNames3 = TypeUtils.getKoltinConstructorParameters(cls);
                                    } else {
                                        strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor2);
                                    }
                                }
                                field5 = field4;
                                if (strArrLookupParameterNames3.length > i16) {
                                    strArr2 = strArrLookupParameterNames3;
                                    field6 = TypeUtils.getField(cls27, strArrLookupParameterNames3[i16], declaredFields);
                                }
                                ArrayList arrayList6 = arrayList5;
                                add(arrayList6, new FieldInfo(strName2, cls, cls32, type2, field6, iOrdinal2, iOf4, iOf5));
                                i16++;
                                parameterTypes = parameterTypes;
                                arrayList5 = arrayList6;
                                methods = methods;
                                parameterAnnotations = parameterAnnotations;
                                cls29 = cls26;
                                strArrLookupParameterNames3 = strArr2;
                                cls30 = cls30;
                                cls28 = cls28;
                            } else {
                                field5 = field4;
                            }
                            field6 = field5;
                            strArr2 = strArrLookupParameterNames3;
                            ArrayList arrayList62 = arrayList5;
                            add(arrayList62, new FieldInfo(strName2, cls, cls32, type2, field6, iOrdinal2, iOf4, iOf5));
                            i16++;
                            parameterTypes = parameterTypes;
                            arrayList5 = arrayList62;
                            methods = methods;
                            parameterAnnotations = parameterAnnotations;
                            cls29 = cls26;
                            strArrLookupParameterNames3 = strArr2;
                            cls30 = cls30;
                            cls28 = cls28;
                        }
                    }
                    cls19 = cls29;
                    cls3 = cls28;
                    arrayList = arrayList5;
                    cls20 = cls30;
                    methodArr7 = methods;
                } else {
                    cls19 = cls29;
                    cls3 = cls28;
                    arrayList = arrayList5;
                    cls20 = cls30;
                    methodArr7 = methods;
                    factoryMethod = getFactoryMethod(cls27, methodArr7, z4);
                    if (factoryMethod == null) {
                        TypeUtils.setAccessible(factoryMethod);
                        Class<?>[] parameterTypes2 = factoryMethod.getParameterTypes();
                        if (parameterTypes2.length > 0) {
                            Annotation[][] parameterAnnotations2 = TypeUtils.getParameterAnnotations(factoryMethod);
                            String[] strArrLookupParameterNames4 = null;
                            int i18 = 0;
                            while (i18 < parameterTypes2.length) {
                                Annotation[] annotationArr3 = parameterAnnotations2[i18];
                                int length2 = annotationArr3.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length2) {
                                        jSONField3 = null;
                                        break;
                                    }
                                    Annotation annotation2 = annotationArr3[i19];
                                    if (annotation2 instanceof JSONField) {
                                        jSONField3 = (JSONField) annotation2;
                                        break;
                                    }
                                    i19++;
                                }
                                if (jSONField3 == null && (!z4 || !TypeUtils.isJacksonCreator(factoryMethod))) {
                                    throw new JSONException("illegal json creator");
                                }
                                if (jSONField3 != null) {
                                    strName = jSONField3.name();
                                    int iOrdinal3 = jSONField3.ordinal();
                                    int iOf6 = SerializerFeature.of(jSONField3.serialzeFeatures());
                                    i14 = iOrdinal3;
                                    iOf3 = Feature.of(jSONField3.parseFeatures());
                                    i15 = iOf6;
                                } else {
                                    strName = null;
                                    i14 = 0;
                                    i15 = 0;
                                    iOf3 = 0;
                                }
                                if (strName == null || strName.length() == 0) {
                                    if (strArrLookupParameterNames4 == null) {
                                        strArrLookupParameterNames4 = ASMUtils.lookupParameterNames(factoryMethod);
                                    }
                                    strName = strArrLookupParameterNames4[i18];
                                }
                                String[] strArr3 = strArrLookupParameterNames4;
                                add(arrayList, new FieldInfo(strName, cls, parameterTypes2[i18], factoryMethod.getGenericParameterTypes()[i18], TypeUtils.getField(cls27, strName, declaredFields), i14, i15, iOf3));
                                i18++;
                                z4 = z3;
                                parameterTypes2 = parameterTypes2;
                                strArrLookupParameterNames4 = strArr3;
                            }
                            return new JavaBeanInfo(cls, builderClass, null, null, factoryMethod, null, jSONType3, arrayList);
                        }
                    } else if (!z5) {
                        String name = cls.getName();
                        if (zIsKotlin && declaredConstructors.length > 0) {
                            strArrLookupParameterNames2 = TypeUtils.getKoltinConstructorParameters(cls);
                            Constructor<?> kotlinConstructor = TypeUtils.getKotlinConstructor(declaredConstructors, strArrLookupParameterNames2);
                            TypeUtils.setAccessible(kotlinConstructor);
                            constructor2 = kotlinConstructor;
                            methodArr = methodArr7;
                            cls21 = cls19;
                        } else {
                            int length3 = declaredConstructors.length;
                            String[] strArr4 = null;
                            int i20 = 0;
                            while (true) {
                                if (i20 >= length3) {
                                    methodArr = methodArr7;
                                    cls21 = cls19;
                                    cls22 = cls20;
                                    cls23 = cls3;
                                    strArr = strArr4;
                                    break;
                                }
                                Constructor<?> constructor3 = declaredConstructors[i20];
                                Class<?>[] parameterTypes3 = constructor3.getParameterTypes();
                                if (name.equals("org.springframework.security.web.authentication.WebAuthenticationDetails")) {
                                    if (parameterTypes3.length == 2) {
                                        cls21 = cls19;
                                        if (parameterTypes3[0] == cls21 && parameterTypes3[1] == cls21) {
                                            constructor3.setAccessible(true);
                                            strArrLookupParameterNames2 = ASMUtils.lookupParameterNames(constructor3);
                                            constructor2 = constructor3;
                                            methodArr = methodArr7;
                                            break;
                                        }
                                    } else {
                                        cls21 = cls19;
                                    }
                                    constructorArr = declaredConstructors;
                                    methodArr = methodArr7;
                                    cls22 = cls20;
                                    cls23 = cls3;
                                } else {
                                    cls21 = cls19;
                                    if (name.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken")) {
                                        if (parameterTypes3.length == 3) {
                                            cls22 = cls20;
                                            constructorArr = declaredConstructors;
                                            if (parameterTypes3[0] == cls22 && parameterTypes3[1] == cls22) {
                                                cls23 = cls3;
                                                if (parameterTypes3[2] == cls23) {
                                                    constructor3.setAccessible(true);
                                                    strArrLookupParameterNames2 = new String[]{"principal", "credentials", "authorities"};
                                                    constructor2 = constructor3;
                                                    methodArr = methodArr7;
                                                    break;
                                                }
                                            }
                                            methodArr = methodArr7;
                                        } else {
                                            constructorArr = declaredConstructors;
                                            cls22 = cls20;
                                        }
                                        cls23 = cls3;
                                        methodArr = methodArr7;
                                    } else {
                                        constructorArr = declaredConstructors;
                                        cls22 = cls20;
                                        cls23 = cls3;
                                        if (name.equals("org.springframework.security.core.authority.SimpleGrantedAuthority")) {
                                            methodArr = methodArr7;
                                            if (parameterTypes3.length == 1 && parameterTypes3[0] == cls21) {
                                                strArr = new String[]{"authority"};
                                                constructor2 = constructor3;
                                                break;
                                            }
                                        } else {
                                            methodArr = methodArr7;
                                            if (((constructor3.getModifiers() & 1) != 0) && (strArrLookupParameterNames = ASMUtils.lookupParameterNames(constructor3)) != null && strArrLookupParameterNames.length != 0 && (constructor2 == null || strArr4 == null || strArrLookupParameterNames.length > strArr4.length)) {
                                                constructor2 = constructor3;
                                                strArr4 = strArrLookupParameterNames;
                                            }
                                        }
                                        i20++;
                                        cls3 = cls23;
                                        cls20 = cls22;
                                        cls19 = cls21;
                                        declaredConstructors = constructorArr;
                                        methodArr7 = methodArr;
                                    }
                                }
                                i20++;
                                cls3 = cls23;
                                cls20 = cls22;
                                cls19 = cls21;
                                declaredConstructors = constructorArr;
                                methodArr7 = methodArr;
                            }
                            Class<?>[] parameterTypes4 = strArr == null ? constructor2.getParameterTypes() : null;
                            if (strArr == null && parameterTypes4.length == strArr.length) {
                                Annotation[][] parameterAnnotations3 = TypeUtils.getParameterAnnotations(constructor2);
                                int i21 = 0;
                                while (i21 < parameterTypes4.length) {
                                    Annotation[] annotationArr4 = parameterAnnotations3[i21];
                                    String str10 = strArr[i21];
                                    int length4 = annotationArr4.length;
                                    int i22 = 0;
                                    while (true) {
                                        cls24 = cls23;
                                        if (i22 >= length4) {
                                            jSONField2 = null;
                                            break;
                                        }
                                        Annotation annotation3 = annotationArr4[i22];
                                        Annotation[] annotationArr5 = annotationArr4;
                                        if (annotation3 instanceof JSONField) {
                                            jSONField2 = (JSONField) annotation3;
                                            break;
                                        }
                                        i22++;
                                        annotationArr4 = annotationArr5;
                                        cls23 = cls24;
                                    }
                                    Class<?> cls33 = parameterTypes4[i21];
                                    Type type3 = constructor2.getGenericParameterTypes()[i21];
                                    Field field7 = TypeUtils.getField(cls27, str10, declaredFields);
                                    if (field7 == null || jSONField2 != null) {
                                        fieldArr9 = declaredFields;
                                        cls25 = cls31;
                                    } else {
                                        fieldArr9 = declaredFields;
                                        cls25 = cls31;
                                        jSONField2 = (JSONField) TypeUtils.getAnnotation(field7, cls25);
                                    }
                                    if (jSONField2 == null) {
                                        if ("org.springframework.security.core.userdetails.User".equals(name) && "password".equals(str10)) {
                                            iOf2 = Feature.InitStringFieldAsEmpty.mask;
                                            iOrdinal = 0;
                                            iOf = 0;
                                        } else {
                                            iOrdinal = 0;
                                            iOf = 0;
                                            iOf2 = 0;
                                        }
                                    } else {
                                        String strName3 = jSONField2.name();
                                        if (strName3.length() != 0) {
                                            str10 = strName3;
                                        }
                                        iOrdinal = jSONField2.ordinal();
                                        iOf = SerializerFeature.of(jSONField2.serialzeFeatures());
                                        iOf2 = Feature.of(jSONField2.parseFeatures());
                                    }
                                    add(arrayList, new FieldInfo(str10, cls, cls33, type3, field7, iOrdinal, iOf, iOf2));
                                    i21++;
                                    cls31 = cls25;
                                    cls22 = cls22;
                                    parameterTypes4 = parameterTypes4;
                                    declaredFields = fieldArr9;
                                    cls23 = cls24;
                                    cls21 = cls21;
                                    strArr = strArr;
                                }
                                cls3 = cls23;
                                cls30 = cls22;
                                cls2 = cls21;
                                fieldArr = declaredFields;
                                cls4 = cls31;
                                if (!zIsKotlin && !cls.getName().equals("javax.servlet.http.Cookie")) {
                                    return new JavaBeanInfo(cls, builderClass, null, constructor2, null, null, jSONType3, arrayList);
                                }
                            } else {
                                throw new JSONException("default constructor not found. " + cls27);
                            }
                        }
                        cls22 = cls20;
                        cls23 = cls3;
                        strArr = strArrLookupParameterNames2;
                        if (strArr == null) {
                        }
                        if (strArr == null) {
                        }
                        throw new JSONException("default constructor not found. " + cls27);
                    }
                }
                fieldArr = declaredFields;
                methodArr = methodArr7;
                cls2 = cls19;
                cls30 = cls20;
                cls4 = cls31;
            } else {
                try {
                    creatorConstructor = cls27.getConstructor(creatorConstructor2.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                    creatorConstructor = null;
                }
                if (creatorConstructor == null) {
                }
                constructor2 = creatorConstructor;
                if (constructor2 == null) {
                    cls19 = cls29;
                    cls3 = cls28;
                    arrayList = arrayList5;
                    cls20 = cls30;
                    methodArr7 = methods;
                    factoryMethod = getFactoryMethod(cls27, methodArr7, z4);
                    if (factoryMethod == null) {
                    }
                    fieldArr = declaredFields;
                    methodArr = methodArr7;
                    cls2 = cls19;
                    cls30 = cls20;
                    cls4 = cls31;
                }
            }
        } else {
            cls2 = cls29;
            cls3 = cls28;
            arrayList = arrayList5;
            methodArr = methods;
            fieldArr = declaredFields;
            cls4 = cls31;
            constructor2 = null;
        }
        if (constructor != null) {
            TypeUtils.setAccessible(constructor);
        }
        String str11 = "set";
        if (builderClass != null) {
            Class<JSONPOJOBuilder> cls34 = JSONPOJOBuilder.class;
            JSONPOJOBuilder jSONPOJOBuilder = (JSONPOJOBuilder) TypeUtils.getAnnotation(builderClass, cls34);
            String strWithPrefix = jSONPOJOBuilder != null ? jSONPOJOBuilder.withPrefix() : null;
            if (strWithPrefix == null) {
                strWithPrefix = "with";
            }
            String str12 = strWithPrefix;
            Method[] methods2 = builderClass.getMethods();
            int length5 = methods2.length;
            int i23 = 0;
            while (i23 < length5) {
                Method method2 = methods2[i23];
                if (!Modifier.isStatic(method2.getModifiers()) && method2.getReturnType().equals(builderClass)) {
                    JSONField superMethodAnnotation = (JSONField) TypeUtils.getAnnotation(method2, cls4);
                    if (superMethodAnnotation == null) {
                        superMethodAnnotation = TypeUtils.getSuperMethodAnnotation(cls27, method2);
                    }
                    JSONField jSONField5 = superMethodAnnotation;
                    if (jSONField5 == null) {
                        propertyNamingStrategy5 = propertyNamingStrategy7;
                        i8 = i23;
                        i9 = length5;
                        methodArr6 = methods2;
                        str5 = str12;
                        cls16 = cls34;
                        str6 = str11;
                        cls17 = cls4;
                        cls18 = builderClass;
                        fieldArr8 = fieldArr;
                        i10 = 3;
                        jSONType2 = jSONType3;
                        arrayList4 = arrayList;
                        i11 = 0;
                        i12 = 0;
                        i13 = 0;
                    } else if (jSONField5.deserialize()) {
                        int iOrdinal4 = jSONField5.ordinal();
                        int iOf7 = SerializerFeature.of(jSONField5.serialzeFeatures());
                        int iOf8 = Feature.of(jSONField5.parseFeatures());
                        if (jSONField5.name().length() != 0) {
                            i8 = i23;
                            i9 = length5;
                            methodArr6 = methods2;
                            cls16 = cls34;
                            fieldArr8 = fieldArr;
                            cls18 = builderClass;
                            propertyNamingStrategy5 = propertyNamingStrategy7;
                            jSONType2 = jSONType3;
                            cls17 = cls4;
                            arrayList4 = arrayList;
                            add(arrayList4, new FieldInfo(jSONField5.name(), method2, null, cls, type, iOrdinal4, iOf7, iOf8, jSONField5, null, null, mapBuildGenericInfo));
                            str8 = str12;
                            str9 = str11;
                        } else {
                            propertyNamingStrategy5 = propertyNamingStrategy7;
                            i8 = i23;
                            i9 = length5;
                            methodArr6 = methods2;
                            str5 = str12;
                            cls16 = cls34;
                            str6 = str11;
                            cls17 = cls4;
                            cls18 = builderClass;
                            fieldArr8 = fieldArr;
                            i10 = 3;
                            jSONType2 = jSONType3;
                            arrayList4 = arrayList;
                            i11 = iOrdinal4;
                            i12 = iOf7;
                            i13 = iOf8;
                        }
                    } else {
                        propertyNamingStrategy5 = propertyNamingStrategy7;
                        i8 = i23;
                        i9 = length5;
                        methodArr6 = methods2;
                        str8 = str12;
                        cls16 = cls34;
                        str9 = str11;
                        cls17 = cls4;
                        cls18 = builderClass;
                        fieldArr8 = fieldArr;
                        jSONType2 = jSONType3;
                        arrayList4 = arrayList;
                    }
                    String name2 = method2.getName();
                    String str13 = str6;
                    if (name2.startsWith(str13) && name2.length() > i10) {
                        sb = new StringBuilder(name2.substring(i10));
                    } else if (str5.length() == 0) {
                        sb = new StringBuilder(name2);
                    } else {
                        str7 = str5;
                        if (name2.startsWith(str7) && name2.length() > str7.length()) {
                            sb = new StringBuilder(name2.substring(str7.length()));
                            cCharAt = sb.charAt(0);
                            if (str7.length() != 0 || Character.isUpperCase(cCharAt)) {
                                sb.setCharAt(0, Character.toLowerCase(cCharAt));
                                str8 = str7;
                                str9 = str13;
                                add(arrayList4, new FieldInfo(sb.toString(), method2, null, cls, type, i11, i12, i13, jSONField5, null, null, mapBuildGenericInfo));
                            }
                        }
                        str8 = str7;
                        str9 = str13;
                    }
                    str7 = str5;
                    cCharAt = sb.charAt(0);
                    if (str7.length() != 0) {
                    }
                    sb.setCharAt(0, Character.toLowerCase(cCharAt));
                    str8 = str7;
                    str9 = str13;
                    add(arrayList4, new FieldInfo(sb.toString(), method2, null, cls, type, i11, i12, i13, jSONField5, null, null, mapBuildGenericInfo));
                }
                i23 = i8 + 1;
                cls27 = cls;
                arrayList = arrayList4;
                str12 = str8;
                cls4 = cls17;
                jSONType3 = jSONType2;
                length5 = i9;
                methods2 = methodArr6;
                cls34 = cls16;
                fieldArr = fieldArr8;
                builderClass = cls18;
                propertyNamingStrategy7 = propertyNamingStrategy5;
                str11 = str9;
            }
            propertyNamingStrategy2 = propertyNamingStrategy7;
            str = str11;
            cls5 = cls4;
            cls6 = builderClass;
            fieldArr2 = fieldArr;
            jSONType = jSONType3;
            arrayList2 = arrayList;
            JSONPOJOBuilder jSONPOJOBuilder2 = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls6, cls34);
            String strBuildMethod = jSONPOJOBuilder2 != null ? jSONPOJOBuilder2.buildMethod() : null;
            if (strBuildMethod == null || strBuildMethod.length() == 0) {
                strBuildMethod = "build";
            }
            c2 = 0;
            try {
                method = cls6.getMethod(strBuildMethod, new Class[0]);
            } catch (NoSuchMethodException | SecurityException unused2) {
            }
            if (method == null) {
                try {
                    method = cls6.getMethod("create", new Class[0]);
                } catch (NoSuchMethodException | SecurityException unused3) {
                }
            }
            if (method != null) {
                TypeUtils.setAccessible(method);
            } else {
                throw new JSONException("buildMethod not found.");
            }
        } else {
            propertyNamingStrategy2 = propertyNamingStrategy7;
            str = "set";
            cls5 = cls4;
            cls6 = builderClass;
            fieldArr2 = fieldArr;
            jSONType = jSONType3;
            arrayList2 = arrayList;
            c2 = 0;
        }
        Method[] methodArr8 = methodArr;
        int length6 = methodArr8.length;
        int i24 = 0;
        while (true) {
            str2 = "get";
            i = 4;
            if (i24 >= length6) {
                break;
            }
            Method method3 = methodArr8[i24];
            int iOrdinal5 = 0;
            int iOf9 = 0;
            int iOf10 = 0;
            String name3 = method3.getName();
            if (Modifier.isStatic(method3.getModifiers())) {
                i4 = i24;
                i5 = length6;
                methodArr5 = methodArr8;
                cls15 = cls6;
                cls10 = cls30;
                cls14 = cls5;
                cls11 = cls2;
                propertyNamingStrategy4 = propertyNamingStrategy2;
                str4 = str;
            } else {
                Class<?> returnType = method3.getReturnType();
                if ((returnType.equals(Void.TYPE) || returnType.equals(method3.getDeclaringClass())) && method3.getDeclaringClass() != cls30) {
                    Class<?>[] parameterTypes5 = method3.getParameterTypes();
                    if (parameterTypes5.length != 0 && parameterTypes5.length <= 2) {
                        Class cls35 = cls5;
                        JSONField jSONField6 = (JSONField) TypeUtils.getAnnotation(method3, cls35);
                        if (jSONField6 == null || parameterTypes5.length != 2) {
                            cls9 = cls35;
                            i4 = i24;
                            i5 = length6;
                            methodArr3 = methodArr8;
                            cls10 = cls30;
                            cls11 = cls2;
                        } else {
                            Method[] methodArr9 = methodArr8;
                            Class<String> cls36 = cls2;
                            if (parameterTypes5[c2] == cls36 && parameterTypes5[1] == cls30) {
                                cls9 = cls35;
                                i4 = i24;
                                i5 = length6;
                                methodArr3 = methodArr9;
                                cls11 = cls36;
                                cls10 = cls30;
                                add(arrayList2, new FieldInfo("", method3, null, cls, type, 0, 0, 0, jSONField6, null, null, mapBuildGenericInfo));
                                cls15 = cls6;
                                cls14 = cls9;
                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                str4 = str;
                                methodArr5 = methodArr3;
                            } else {
                                cls9 = cls35;
                                i4 = i24;
                                i5 = length6;
                                cls10 = cls30;
                                methodArr3 = methodArr9;
                                cls11 = cls36;
                            }
                        }
                        if (parameterTypes5.length != 1) {
                            cls15 = cls6;
                            cls14 = cls9;
                        } else {
                            Class cls37 = cls9;
                            JSONField superMethodAnnotation2 = jSONField6 == null ? TypeUtils.getSuperMethodAnnotation(cls, method3) : jSONField6;
                            if (superMethodAnnotation2 != null || name3.length() >= 4) {
                                if (superMethodAnnotation2 != null) {
                                    if (superMethodAnnotation2.deserialize()) {
                                        iOrdinal5 = superMethodAnnotation2.ordinal();
                                        iOf9 = SerializerFeature.of(superMethodAnnotation2.serialzeFeatures());
                                        iOf10 = Feature.of(superMethodAnnotation2.parseFeatures());
                                        if (superMethodAnnotation2.name().length() != 0) {
                                            cls12 = cls37;
                                            add(arrayList2, new FieldInfo(superMethodAnnotation2.name(), method3, null, cls, type, iOrdinal5, iOf9, iOf10, superMethodAnnotation2, null, null, mapBuildGenericInfo));
                                            cls15 = cls6;
                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                            str4 = str;
                                        }
                                        methodArr5 = methodArr3;
                                        cls14 = cls12;
                                    }
                                } else {
                                    cls12 = cls37;
                                    String str14 = str;
                                    if ((superMethodAnnotation2 != null || name3.startsWith(str14)) && cls6 == null) {
                                        char cCharAt2 = name3.charAt(3);
                                        if (zIsKotlin) {
                                            arrayList3 = new ArrayList();
                                            methodArr4 = methodArr3;
                                            for (int i25 = 0; i25 < methodArr4.length; i25++) {
                                                if (methodArr4[i25].getName().startsWith("get")) {
                                                    arrayList3.add(methodArr4[i25].getName());
                                                }
                                            }
                                        } else {
                                            methodArr4 = methodArr3;
                                            arrayList3 = null;
                                        }
                                        if (Character.isUpperCase(cCharAt2) || cCharAt2 > 512) {
                                            cls13 = cls;
                                            fieldArr5 = fieldArr2;
                                            if (zIsKotlin) {
                                                StringBuilder sbA = ko4.a("g");
                                                sbA.append(name3.substring(1));
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(sbA.toString());
                                            } else if (TypeUtils.compatibleWithJavaBean) {
                                                propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                            } else {
                                                propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                            }
                                        } else {
                                            if (cCharAt2 != '_') {
                                                cls13 = cls;
                                                fieldArr7 = fieldArr2;
                                                if (cCharAt2 == 'f') {
                                                    propertyNameByMethodName2 = name3.substring(3);
                                                } else if (name3.length() >= 5 && Character.isUpperCase(name3.charAt(4))) {
                                                    propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                } else {
                                                    propertyNameByMethodName2 = name3.substring(3);
                                                    field2 = TypeUtils.getField(cls13, propertyNameByMethodName2, fieldArr7);
                                                    if (field2 == null) {
                                                        fieldArr2 = fieldArr7;
                                                        methodArr5 = methodArr4;
                                                        cls15 = cls6;
                                                        str4 = str14;
                                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        cls14 = cls12;
                                                    }
                                                }
                                                fieldArr5 = fieldArr7;
                                            } else if (zIsKotlin) {
                                                StringBuilder sbA2 = ko4.a("g");
                                                sbA2.append(name3.substring(1));
                                                if (arrayList3.contains(sbA2.toString())) {
                                                    propertyNameByMethodName2 = name3.substring(3);
                                                } else {
                                                    StringBuilder sbA3 = ko4.a("is");
                                                    sbA3.append(name3.substring(3));
                                                    propertyNameByMethodName2 = sbA3.toString();
                                                }
                                                cls13 = cls;
                                                fieldArr7 = fieldArr2;
                                                field2 = TypeUtils.getField(cls13, propertyNameByMethodName2, fieldArr7);
                                            } else {
                                                cls13 = cls;
                                                fieldArr7 = fieldArr2;
                                                String strSubstring = name3.substring(4);
                                                Field field8 = TypeUtils.getField(cls13, strSubstring, fieldArr7);
                                                if (field8 != null || (field8 = TypeUtils.getField(cls13, (propertyNameByMethodName2 = name3.substring(3)), fieldArr7)) == null) {
                                                    propertyNameByMethodName2 = strSubstring;
                                                }
                                                field2 = field8;
                                            }
                                            fieldArr5 = fieldArr7;
                                            if (field2 == null) {
                                                field2 = TypeUtils.getField(cls13, propertyNameByMethodName2, fieldArr5);
                                            }
                                            if (field2 != null && parameterTypes5[0] == Boolean.TYPE) {
                                                StringBuilder sbA4 = ko4.a("is");
                                                sbA4.append(Character.toUpperCase(propertyNameByMethodName2.charAt(0)));
                                                sbA4.append(propertyNameByMethodName2.substring(1));
                                                field3 = TypeUtils.getField(cls13, sbA4.toString(), fieldArr5);
                                                if (field3 != null) {
                                                }
                                                propertyNamingStrategy3 = propertyNamingStrategy2;
                                                if (propertyNamingStrategy3 != null) {
                                                }
                                                fieldArr2 = fieldArr6;
                                                cls15 = cls6;
                                                propertyNamingStrategy4 = propertyNamingStrategy3;
                                                add(arrayList2, new FieldInfo(propertyNameByMethodName2, method3, field3, cls, type, iOrdinal5, i6, i7, superMethodAnnotation2, jSONField, null, mapBuildGenericInfo));
                                            } else {
                                                field3 = field2;
                                                if (field3 != null) {
                                                    JSONField jSONField7 = (JSONField) TypeUtils.getAnnotation(field3, cls12);
                                                    if (jSONField7 != null) {
                                                        if (jSONField7.deserialize()) {
                                                            iOrdinal5 = jSONField7.ordinal();
                                                            iOf9 = SerializerFeature.of(jSONField7.serialzeFeatures());
                                                            iOf10 = Feature.of(jSONField7.parseFeatures());
                                                            if (jSONField7.name().length() != 0) {
                                                                cls14 = cls12;
                                                                str4 = str14;
                                                                methodArr5 = methodArr4;
                                                                add(arrayList2, new FieldInfo(jSONField7.name(), method3, field3, cls, type, iOrdinal5, iOf9, iOf10, superMethodAnnotation2, jSONField7, null, mapBuildGenericInfo));
                                                                cls15 = cls6;
                                                                fieldArr2 = fieldArr5;
                                                                propertyNamingStrategy4 = propertyNamingStrategy2;
                                                            }
                                                        } else {
                                                            cls14 = cls12;
                                                            fieldArr2 = fieldArr5;
                                                            methodArr5 = methodArr4;
                                                            cls15 = cls6;
                                                            str4 = str14;
                                                            propertyNamingStrategy4 = propertyNamingStrategy2;
                                                        }
                                                    }
                                                    cls14 = cls12;
                                                    methodArr5 = methodArr4;
                                                    str4 = str14;
                                                    fieldArr6 = fieldArr5;
                                                    i6 = iOf9;
                                                    i7 = iOf10;
                                                    jSONField = jSONField7;
                                                } else {
                                                    methodArr5 = methodArr4;
                                                    str4 = str14;
                                                    cls14 = cls12;
                                                    fieldArr6 = fieldArr5;
                                                    jSONField = null;
                                                    i6 = iOf9;
                                                    i7 = iOf10;
                                                }
                                                propertyNamingStrategy3 = propertyNamingStrategy2;
                                                if (propertyNamingStrategy3 != null) {
                                                    propertyNameByMethodName2 = propertyNamingStrategy3.translate(propertyNameByMethodName2);
                                                }
                                                fieldArr2 = fieldArr6;
                                                cls15 = cls6;
                                                propertyNamingStrategy4 = propertyNamingStrategy3;
                                                add(arrayList2, new FieldInfo(propertyNameByMethodName2, method3, field3, cls, type, iOrdinal5, i6, i7, superMethodAnnotation2, jSONField, null, mapBuildGenericInfo));
                                            }
                                        }
                                        field2 = null;
                                        if (field2 == null) {
                                        }
                                        if (field2 != null) {
                                        }
                                        field3 = field2;
                                        if (field3 != null) {
                                        }
                                        propertyNamingStrategy3 = propertyNamingStrategy2;
                                        if (propertyNamingStrategy3 != null) {
                                        }
                                        fieldArr2 = fieldArr6;
                                        cls15 = cls6;
                                        propertyNamingStrategy4 = propertyNamingStrategy3;
                                        add(arrayList2, new FieldInfo(propertyNameByMethodName2, method3, field3, cls, type, iOrdinal5, i6, i7, superMethodAnnotation2, jSONField, null, mapBuildGenericInfo));
                                    } else {
                                        cls15 = cls6;
                                        str4 = str14;
                                        propertyNamingStrategy4 = propertyNamingStrategy2;
                                        methodArr5 = methodArr3;
                                        cls14 = cls12;
                                    }
                                }
                            }
                            cls14 = cls37;
                            cls15 = cls6;
                        }
                        propertyNamingStrategy4 = propertyNamingStrategy2;
                        str4 = str;
                        methodArr5 = methodArr3;
                    }
                }
            }
            i24 = i4 + 1;
            propertyNamingStrategy2 = propertyNamingStrategy4;
            cls2 = cls11;
            cls30 = cls10;
            methodArr8 = methodArr5;
            length6 = i5;
            str = str4;
            cls6 = cls15;
            cls5 = cls14;
            c2 = 0;
        }
        Class<?> cls38 = cls6;
        Class cls39 = cls5;
        PropertyNamingStrategy propertyNamingStrategy8 = propertyNamingStrategy2;
        computeFields(cls, type, propertyNamingStrategy8, arrayList2, cls.getFields());
        Method[] methods3 = cls.getMethods();
        int length7 = methods3.length;
        int i26 = 0;
        while (i26 < length7) {
            Method method4 = methods3[i26];
            String name4 = method4.getName();
            if (name4.length() >= i && !Modifier.isStatic(method4.getModifiers()) && cls38 == null && name4.startsWith(str2) && Character.isUpperCase(name4.charAt(3)) && method4.getParameterTypes().length == 0) {
                Class<Collection> cls40 = cls3;
                if (cls40.isAssignableFrom(method4.getReturnType()) || Map.class.isAssignableFrom(method4.getReturnType()) || AtomicBoolean.class == method4.getReturnType() || AtomicInteger.class == method4.getReturnType() || AtomicLong.class == method4.getReturnType()) {
                    Class cls41 = cls39;
                    JSONField jSONField8 = (JSONField) TypeUtils.getAnnotation(method4, cls41);
                    if (jSONField8 == null || !jSONField8.deserialize()) {
                        if (jSONField8 != null && jSONField8.name().length() > 0) {
                            propertyNameByMethodName = jSONField8.name();
                            field = null;
                            fieldArr3 = fieldArr2;
                        } else {
                            propertyNameByMethodName = TypeUtils.getPropertyNameByMethodName(name4);
                            fieldArr3 = fieldArr2;
                            Field field9 = TypeUtils.getField(cls, propertyNameByMethodName, fieldArr3);
                            if (field9 == null) {
                                field = null;
                            } else {
                                JSONField jSONField9 = (JSONField) TypeUtils.getAnnotation(field9, cls41);
                                if (jSONField9 == null || jSONField9.deserialize()) {
                                    if (cls40.isAssignableFrom(method4.getReturnType()) || Map.class.isAssignableFrom(method4.getReturnType())) {
                                        field = field9;
                                    }
                                }
                                fieldArr4 = fieldArr3;
                                cls7 = cls41;
                                cls8 = cls40;
                                str3 = str2;
                                i2 = i26;
                                i3 = length7;
                                methodArr2 = methods3;
                            }
                            i26 = i2 + 1;
                            length7 = i3;
                            str2 = str3;
                            methods3 = methodArr2;
                            cls39 = cls7;
                            cls3 = cls8;
                            fieldArr2 = fieldArr4;
                            i = 4;
                        }
                        if (propertyNamingStrategy8 != null) {
                            propertyNameByMethodName = propertyNamingStrategy8.translate(propertyNameByMethodName);
                        }
                        String str15 = propertyNameByMethodName;
                        if (getField(arrayList2, str15) == null) {
                            fieldArr4 = fieldArr3;
                            cls7 = cls41;
                            cls8 = cls40;
                            str3 = str2;
                            i2 = i26;
                            i3 = length7;
                            methodArr2 = methods3;
                            add(arrayList2, new FieldInfo(str15, method4, field, cls, type, 0, 0, 0, jSONField8, null, null, mapBuildGenericInfo));
                            i26 = i2 + 1;
                            length7 = i3;
                            str2 = str3;
                            methods3 = methodArr2;
                            cls39 = cls7;
                            cls3 = cls8;
                            fieldArr2 = fieldArr4;
                            i = 4;
                        }
                        fieldArr4 = fieldArr3;
                        cls7 = cls41;
                        cls8 = cls40;
                        str3 = str2;
                        i2 = i26;
                        i3 = length7;
                        methodArr2 = methods3;
                    } else {
                        cls7 = cls41;
                        cls8 = cls40;
                        str3 = str2;
                        i2 = i26;
                        i3 = length7;
                        methodArr2 = methods3;
                        fieldArr4 = fieldArr2;
                    }
                    i26 = i2 + 1;
                    length7 = i3;
                    str2 = str3;
                    methods3 = methodArr2;
                    cls39 = cls7;
                    cls3 = cls8;
                    fieldArr2 = fieldArr4;
                    i = 4;
                } else {
                    cls8 = cls40;
                    str3 = str2;
                    i2 = i26;
                    i3 = length7;
                    methodArr2 = methods3;
                }
            } else {
                str3 = str2;
                i2 = i26;
                i3 = length7;
                methodArr2 = methods3;
                cls8 = cls3;
            }
            fieldArr4 = fieldArr2;
            cls7 = cls39;
            i26 = i2 + 1;
            length7 = i3;
            str2 = str3;
            methods3 = methodArr2;
            cls39 = cls7;
            cls3 = cls8;
            fieldArr2 = fieldArr4;
            i = 4;
        }
        Field[] fieldArr10 = fieldArr2;
        if (arrayList2.size() == 0) {
            if (TypeUtils.isXmlField(cls) ? true : z) {
                for (Class<?> superclass2 = cls; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                    computeFields(cls, type, propertyNamingStrategy8, arrayList2, fieldArr10);
                }
            }
        }
        return new JavaBeanInfo(cls, cls38, constructor, constructor2, factoryMethod, method, jSONType, arrayList2);
    }
}
