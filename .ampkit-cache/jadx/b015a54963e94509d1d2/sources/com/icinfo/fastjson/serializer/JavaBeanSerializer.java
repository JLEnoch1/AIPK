package com.icinfo.fastjson.serializer;

import com.bouncycastle.util.a;
import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.PropertyNamingStrategy;
import com.icinfo.fastjson.annotation.JSONField;
import com.icinfo.fastjson.annotation.JSONType;
import com.icinfo.fastjson.util.FieldInfo;
import com.icinfo.fastjson.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
    public SerializeBeanInfo beanInfo;
    public final FieldSerializer[] getters;
    private volatile transient long[] hashArray;
    private volatile transient short[] hashArrayMapping;
    public final FieldSerializer[] sortedGetters;

    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (Map<String, String>) null);
    }

    public static Map<String, String> createAliasMap(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, str);
        }
        return map;
    }

    public boolean applyLabel(JSONSerializer jSONSerializer, String str) {
        List<LabelFilter> list = jSONSerializer.labelFilters;
        if (list != null) {
            Iterator<LabelFilter> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().apply(str)) {
                    return false;
                }
            }
        }
        List<LabelFilter> list2 = this.labelFilters;
        if (list2 == null) {
            return true;
        }
        Iterator<LabelFilter> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (!it2.next().apply(str)) {
                return false;
            }
        }
        return true;
    }

    public BeanContext getBeanContext(int i) {
        return this.sortedGetters[i].fieldContext;
    }

    public Set<String> getFieldNames(Object obj) {
        HashSet hashSet = new HashSet();
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                hashSet.add(fieldSerializer.fieldInfo.name);
            }
        }
        return hashSet;
    }

    public FieldSerializer getFieldSerializer(String str) {
        if (str == null) {
            return null;
        }
        int length = this.sortedGetters.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedGetters[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return this.sortedGetters[i2];
                }
                length = i2 - 1;
            }
        }
        return null;
    }

    public Type getFieldType(int i) {
        return this.sortedGetters[i].fieldInfo.fieldType;
    }

    public Object getFieldValue(Object obj, String str) {
        FieldSerializer fieldSerializer = getFieldSerializer(str);
        if (fieldSerializer == null) {
            throw new JSONException(a.a("field not found. ", str));
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException(a.a("getFieldValue error.", str), e);
        } catch (InvocationTargetException e2) {
            throw new JSONException(a.a("getFieldValue error.", str), e2);
        }
    }

    public List<Object> getFieldValues(Object obj) {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            arrayList.add(fieldSerializer.getPropertyValue(obj));
        }
        return arrayList;
    }

    public Map<String, Object> getFieldValuesMap(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            boolean zIsEnabled = SerializerFeature.isEnabled(fieldSerializer.features, SerializerFeature.SkipTransientField);
            FieldInfo fieldInfo = fieldSerializer.fieldInfo;
            if (!zIsEnabled || fieldInfo == null || !fieldInfo.fieldTransient) {
                if (fieldInfo.unwrapped) {
                    Object json = JSON.toJSON(fieldSerializer.getPropertyValue(obj));
                    if (json instanceof Map) {
                        linkedHashMap.putAll((Map) json);
                    } else {
                        linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                    }
                } else {
                    linkedHashMap.put(fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                }
            }
        }
        return linkedHashMap;
    }

    public List<Object> getObjectFieldValues(Object obj) {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            Class<?> cls = fieldSerializer.fieldInfo.fieldClass;
            if (!cls.isPrimitive() && !cls.getName().startsWith("java.lang.")) {
                arrayList.add(fieldSerializer.getPropertyValue(obj));
            }
        }
        return arrayList;
    }

    public int getSize(Object obj) {
        int i = 0;
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                i++;
            }
        }
        return i;
    }

    public Class<?> getType() {
        return this.beanInfo.beanType;
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer) {
        return isWriteAsArray(jSONSerializer, 0);
    }

    @Override // com.icinfo.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public char writeAfter(JSONSerializer jSONSerializer, Object obj, char c2) {
        List<AfterFilter> list = jSONSerializer.afterFilters;
        if (list != null) {
            Iterator<AfterFilter> it = list.iterator();
            while (it.hasNext()) {
                c2 = it.next().writeAfter(jSONSerializer, obj, c2);
            }
        }
        List<AfterFilter> list2 = this.afterFilters;
        if (list2 != null) {
            Iterator<AfterFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c2 = it2.next().writeAfter(jSONSerializer, obj, c2);
            }
        }
        return c2;
    }

    public void writeAsArray(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArrayNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public char writeBefore(JSONSerializer jSONSerializer, Object obj, char c2) {
        List<BeforeFilter> list = jSONSerializer.beforeFilters;
        if (list != null) {
            Iterator<BeforeFilter> it = list.iterator();
            while (it.hasNext()) {
                c2 = it.next().writeBefore(jSONSerializer, obj, c2);
            }
        }
        List<BeforeFilter> list2 = this.beforeFilters;
        if (list2 != null) {
            Iterator<BeforeFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c2 = it2.next().writeBefore(jSONSerializer, obj, c2);
            }
        }
        return c2;
    }

    public void writeClassName(JSONSerializer jSONSerializer, String str, Object obj) {
        if (str == null) {
            str = jSONSerializer.config.typeKey;
        }
        jSONSerializer.out.writeFieldName(str, false);
        String name = this.beanInfo.typeName;
        if (name == null) {
            Class<?> superclass = obj.getClass();
            if (TypeUtils.isProxy(superclass)) {
                superclass = superclass.getSuperclass();
            }
            name = superclass.getName();
        }
        jSONSerializer.write(name);
    }

    public void writeDirectNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeNoneASM(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public boolean writeReference(JSONSerializer jSONSerializer, Object obj, int i) {
        IdentityHashMap<Object, SerialContext> identityHashMap;
        SerialContext serialContext = jSONSerializer.context;
        int i2 = SerializerFeature.DisableCircularReferenceDetect.mask;
        if (serialContext == null || (serialContext.features & i2) != 0 || (i & i2) != 0 || (identityHashMap = jSONSerializer.references) == null || !identityHashMap.containsKey(obj)) {
            return false;
        }
        jSONSerializer.writeReference(obj);
        return true;
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, createAliasMap(strArr));
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer, int i) {
        int i2 = SerializerFeature.BeanToArray.mask;
        return ((this.beanInfo.features & i2) == 0 && !jSONSerializer.out.beanToArray && (i & i2) == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x029e A[Catch: Exception -> 0x046f, all -> 0x04e0, TryCatch #0 {all -> 0x04e0, blocks: (B:114:0x0194, B:117:0x019c, B:119:0x01a8, B:121:0x01b3, B:123:0x01bd, B:126:0x01c7, B:128:0x01d3, B:130:0x01d7, B:133:0x01de, B:135:0x01e2, B:136:0x01e6, B:138:0x01eb, B:140:0x01ee, B:142:0x01f4, B:144:0x0200, B:146:0x0204, B:149:0x020b, B:152:0x0212, B:154:0x0217, B:157:0x021b, B:159:0x0223, B:161:0x022f, B:163:0x0233, B:166:0x023a, B:168:0x023e, B:169:0x0243, B:171:0x0248, B:173:0x024b, B:174:0x0250, B:176:0x0258, B:178:0x0264, B:180:0x0268, B:183:0x026f, B:185:0x0273, B:186:0x0278, B:188:0x027d, B:190:0x0280, B:192:0x0287, B:194:0x028b, B:196:0x0295, B:200:0x029e, B:202:0x02a2, B:204:0x02ab, B:206:0x02b2, B:208:0x02b8, B:210:0x02bc, B:213:0x02c7, B:215:0x02cb, B:217:0x02cf, B:220:0x02da, B:222:0x02de, B:224:0x02e2, B:227:0x02ed, B:229:0x02f1, B:231:0x02f5, B:234:0x0303, B:236:0x0307, B:238:0x030b, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:256:0x0342, B:258:0x0346, B:260:0x034a, B:263:0x0355, B:265:0x0362, B:270:0x036e, B:272:0x0374, B:329:0x0430, B:331:0x0434, B:333:0x0438, B:336:0x0441, B:338:0x0449, B:339:0x0451, B:341:0x0457, B:277:0x037f, B:278:0x0382, B:280:0x0388, B:282:0x0394, B:289:0x03a9, B:294:0x03b3, B:298:0x03c3, B:301:0x03cb, B:304:0x03d5, B:306:0x03dd, B:307:0x03e6, B:309:0x03ef, B:311:0x03f6, B:312:0x03fa, B:314:0x03fd, B:315:0x0401, B:316:0x0405, B:318:0x040a, B:319:0x040e, B:320:0x0412, B:322:0x0416, B:324:0x041a, B:327:0x0429, B:328:0x042d, B:295:0x03bb, B:357:0x0481, B:375:0x04be, B:377:0x04c6, B:379:0x04ce, B:381:0x04d6), top: B:420:0x0194 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02b2 A[Catch: Exception -> 0x046f, all -> 0x04e0, TryCatch #0 {all -> 0x04e0, blocks: (B:114:0x0194, B:117:0x019c, B:119:0x01a8, B:121:0x01b3, B:123:0x01bd, B:126:0x01c7, B:128:0x01d3, B:130:0x01d7, B:133:0x01de, B:135:0x01e2, B:136:0x01e6, B:138:0x01eb, B:140:0x01ee, B:142:0x01f4, B:144:0x0200, B:146:0x0204, B:149:0x020b, B:152:0x0212, B:154:0x0217, B:157:0x021b, B:159:0x0223, B:161:0x022f, B:163:0x0233, B:166:0x023a, B:168:0x023e, B:169:0x0243, B:171:0x0248, B:173:0x024b, B:174:0x0250, B:176:0x0258, B:178:0x0264, B:180:0x0268, B:183:0x026f, B:185:0x0273, B:186:0x0278, B:188:0x027d, B:190:0x0280, B:192:0x0287, B:194:0x028b, B:196:0x0295, B:200:0x029e, B:202:0x02a2, B:204:0x02ab, B:206:0x02b2, B:208:0x02b8, B:210:0x02bc, B:213:0x02c7, B:215:0x02cb, B:217:0x02cf, B:220:0x02da, B:222:0x02de, B:224:0x02e2, B:227:0x02ed, B:229:0x02f1, B:231:0x02f5, B:234:0x0303, B:236:0x0307, B:238:0x030b, B:241:0x0318, B:243:0x031c, B:245:0x0320, B:248:0x032e, B:250:0x0332, B:252:0x0336, B:256:0x0342, B:258:0x0346, B:260:0x034a, B:263:0x0355, B:265:0x0362, B:270:0x036e, B:272:0x0374, B:329:0x0430, B:331:0x0434, B:333:0x0438, B:336:0x0441, B:338:0x0449, B:339:0x0451, B:341:0x0457, B:277:0x037f, B:278:0x0382, B:280:0x0388, B:282:0x0394, B:289:0x03a9, B:294:0x03b3, B:298:0x03c3, B:301:0x03cb, B:304:0x03d5, B:306:0x03dd, B:307:0x03e6, B:309:0x03ef, B:311:0x03f6, B:312:0x03fa, B:314:0x03fd, B:315:0x0401, B:316:0x0405, B:318:0x040a, B:319:0x040e, B:320:0x0412, B:322:0x0416, B:324:0x041a, B:327:0x0429, B:328:0x042d, B:295:0x03bb, B:357:0x0481, B:375:0x04be, B:377:0x04c6, B:379:0x04ce, B:381:0x04d6), top: B:420:0x0194 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x046c A[PHI: r28 r30 r31
      0x046c: PHI (r28v3 int) = (r28v2 int), (r28v4 int) binds: [B:348:0x0465, B:102:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x046c: PHI (r30v4 char) = (r30v3 char), (r30v5 char) binds: [B:348:0x0465, B:102:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x046c: PHI (r31v8 com.icinfo.fastjson.serializer.SerialContext) = (r31v7 com.icinfo.fastjson.serializer.SerialContext), (r31v9 com.icinfo.fastjson.serializer.SerialContext) binds: [B:348:0x0465, B:102:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x051b A[Catch: all -> 0x059a, TRY_ENTER, TryCatch #10 {all -> 0x059a, blocks: (B:395:0x04f7, B:398:0x051b, B:406:0x0569, B:408:0x056f, B:409:0x0587, B:411:0x058b, B:415:0x0594, B:416:0x0599, B:400:0x0530, B:402:0x0534, B:404:0x0538, B:405:0x0553), top: B:436:0x04f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x056f A[Catch: all -> 0x059a, TryCatch #10 {all -> 0x059a, blocks: (B:395:0x04f7, B:398:0x051b, B:406:0x0569, B:408:0x056f, B:409:0x0587, B:411:0x058b, B:415:0x0594, B:416:0x0599, B:400:0x0530, B:402:0x0534, B:404:0x0538, B:405:0x0553), top: B:436:0x04f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x058b A[Catch: all -> 0x059a, TryCatch #10 {all -> 0x059a, blocks: (B:395:0x04f7, B:398:0x051b, B:406:0x0569, B:408:0x056f, B:409:0x0587, B:411:0x058b, B:415:0x0594, B:416:0x0599, B:400:0x0530, B:402:0x0534, B:404:0x0538, B:405:0x0553), top: B:436:0x04f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws Throwable {
        SerialContext serialContext;
        FieldSerializer fieldSerializer;
        FieldSerializer fieldSerializer2;
        FieldInfo fieldInfo;
        Throwable cause;
        boolean z2;
        SerialContext serialContext2;
        char c2;
        int i2;
        boolean z3;
        SerialContext serialContext3;
        FieldSerializer fieldSerializer3;
        Object propertyValueDirect;
        char c3;
        boolean z4;
        boolean z5;
        Object obj3 = obj;
        Type type2 = type;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj3 == null) {
            serializeWriter.writeNull();
            return;
        }
        if (writeReference(jSONSerializer, obj3, i)) {
            return;
        }
        FieldSerializer[] fieldSerializerArr = serializeWriter.sortField ? this.sortedGetters : this.getters;
        SerialContext serialContext4 = jSONSerializer.context;
        if (!this.beanInfo.beanType.isEnum()) {
            jSONSerializer.setContext(serialContext4, obj, obj2, this.beanInfo.features, i);
        }
        boolean zIsWriteAsArray = isWriteAsArray(jSONSerializer, i);
        char c4 = zIsWriteAsArray ? '[' : '{';
        char c5 = zIsWriteAsArray ? ']' : '}';
        if (!z) {
            try {
                try {
                    serializeWriter.append(c4);
                } catch (Throwable th) {
                    th = th;
                    serialContext = serialContext4;
                }
            } catch (Exception e) {
                e = e;
                serialContext = serialContext4;
                fieldSerializer = null;
                fieldSerializer2 = fieldSerializer;
                try {
                    String str = "write javaBean error, fastjson version 1.2.75, class " + obj.getClass().getName();
                    if (obj2 == null) {
                    }
                    if (e.getMessage() != null) {
                    }
                    if (e instanceof InvocationTargetException) {
                    }
                    if (cause == null) {
                    }
                    throw new JSONException(str, e);
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        if (fieldSerializerArr.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
            jSONSerializer.incrementIndent();
            jSONSerializer.println();
        }
        int i3 = this.beanInfo.features;
        SerializerFeature serializerFeature = SerializerFeature.WriteClassName;
        int i4 = serializerFeature.mask;
        if ((i3 & i4) != 0 || (i & i4) != 0 || jSONSerializer.isWriteClassName(type2, obj3)) {
            Class<?> cls = obj.getClass();
            if (cls != ((cls == type2 || !(type2 instanceof WildcardType)) ? type2 : TypeUtils.getClass(type))) {
                writeClassName(jSONSerializer, this.beanInfo.typeKey, obj3);
                z2 = true;
            } else {
                z2 = false;
            }
            char c6 = z2 ? ',' : (char) 0;
            boolean zIsEnabled = serializeWriter.isEnabled(serializerFeature);
            boolean z6 = writeBefore(jSONSerializer, obj3, c6) == ',';
            boolean zIsEnabled2 = serializeWriter.isEnabled(SerializerFeature.SkipTransientField);
            boolean zIsEnabled3 = serializeWriter.isEnabled(SerializerFeature.IgnoreNonFieldGetter);
            boolean z7 = z6;
            fieldSerializer = null;
            int i5 = 0;
            while (i5 < fieldSerializerArr.length) {
                try {
                    try {
                        fieldSerializer2 = fieldSerializerArr[i5];
                        FieldInfo fieldInfo2 = fieldSerializer2.fieldInfo;
                        Field field = fieldInfo2.field;
                        FieldSerializer[] fieldSerializerArr2 = fieldSerializerArr;
                        String str2 = fieldInfo2.name;
                        SerialContext serialContext5 = serialContext4;
                        try {
                            try {
                                Class<?> cls2 = fieldInfo2.fieldClass;
                                boolean zIsEnabled4 = SerializerFeature.isEnabled(serializeWriter.features, fieldInfo2.serialzeFeatures, SerializerFeature.UseSingleQuotes);
                                boolean z8 = serializeWriter.quoteFieldNames && !zIsEnabled4;
                                if (zIsEnabled2) {
                                    try {
                                        if (fieldInfo2.fieldTransient) {
                                            i2 = i5;
                                            c2 = c5;
                                            serialContext2 = serialContext5;
                                        } else if (!zIsEnabled3 || field != null) {
                                            if (!applyName(jSONSerializer, obj3, str2) || !applyLabel(jSONSerializer, fieldInfo2.label)) {
                                                z3 = zIsWriteAsArray;
                                                i2 = i5;
                                                c2 = c5;
                                                serialContext2 = serialContext5;
                                            }
                                            String str3 = this.beanInfo.typeKey;
                                            if (str3 == null || !str2.equals(str3) || !jSONSerializer.isWriteClassName(type2, obj3)) {
                                                try {
                                                    if (z3) {
                                                        fieldSerializer3 = fieldSerializer;
                                                    } else {
                                                        try {
                                                            propertyValueDirect = fieldSerializer2.getPropertyValueDirect(obj3);
                                                            fieldSerializer3 = fieldSerializer;
                                                        } catch (InvocationTargetException e2) {
                                                            try {
                                                                if (!serializeWriter.isEnabled(SerializerFeature.IgnoreErrorGetter)) {
                                                                    serialContext3 = serialContext5;
                                                                    try {
                                                                        throw e2;
                                                                    } catch (Exception e3) {
                                                                        e = e3;
                                                                        serialContext = serialContext3;
                                                                        String str4 = "write javaBean error, fastjson version 1.2.75, class " + obj.getClass().getName();
                                                                        if (obj2 == null) {
                                                                        }
                                                                        if (e.getMessage() != null) {
                                                                        }
                                                                        if (e instanceof InvocationTargetException) {
                                                                        }
                                                                        if (cause == null) {
                                                                        }
                                                                        throw new JSONException(str4, e);
                                                                    }
                                                                }
                                                                fieldSerializer3 = fieldSerializer2;
                                                                propertyValueDirect = null;
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                serialContext3 = serialContext5;
                                                            }
                                                        }
                                                        if (apply(jSONSerializer, obj3, str2, propertyValueDirect)) {
                                                            i2 = i5;
                                                            c2 = c5;
                                                            serialContext2 = serialContext5;
                                                        } else {
                                                            if (cls2 == String.class) {
                                                                try {
                                                                    if ("trim".equals(fieldInfo2.format) && propertyValueDirect != null) {
                                                                        propertyValueDirect = ((String) propertyValueDirect).trim();
                                                                    }
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    serialContext = serialContext5;
                                                                    fieldSerializer = fieldSerializer3;
                                                                    fieldSerializer2 = fieldSerializer;
                                                                    String str42 = "write javaBean error, fastjson version 1.2.75, class " + obj.getClass().getName();
                                                                    if (obj2 == null) {
                                                                    }
                                                                    if (e.getMessage() != null) {
                                                                    }
                                                                    if (e instanceof InvocationTargetException) {
                                                                    }
                                                                    if (cause == null) {
                                                                    }
                                                                    throw new JSONException(str42, e);
                                                                }
                                                            }
                                                            String strProcessKey = processKey(jSONSerializer, obj3, str2, propertyValueDirect);
                                                            i2 = i5;
                                                            c2 = c5;
                                                            serialContext2 = serialContext5;
                                                            try {
                                                                try {
                                                                    Object objProcessValue = processValue(jSONSerializer, fieldSerializer2.fieldContext, obj, str2, propertyValueDirect, i);
                                                                    if (objProcessValue == null) {
                                                                        int iOf = fieldInfo2.serialzeFeatures;
                                                                        JSONField annotation = fieldInfo2.getAnnotation();
                                                                        JSONType jSONType = this.beanInfo.jsonType;
                                                                        if (jSONType != null) {
                                                                            iOf |= SerializerFeature.of(jSONType.serialzeFeatures());
                                                                        }
                                                                        if (annotation != null && !"".equals(annotation.defaultValue())) {
                                                                            objProcessValue = annotation.defaultValue();
                                                                        } else if (cls2 == Boolean.class) {
                                                                            int i6 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                                            int i7 = SerializerFeature.WriteMapNullValue.mask;
                                                                            int i8 = i6 | i7;
                                                                            if (zIsWriteAsArray || (iOf & i8) != 0 || (i8 & serializeWriter.features) != 0) {
                                                                                if ((iOf & i6) != 0) {
                                                                                    objProcessValue = Boolean.FALSE;
                                                                                } else if ((i6 & serializeWriter.features) != 0 && (iOf & i7) == 0) {
                                                                                    objProcessValue = Boolean.FALSE;
                                                                                }
                                                                            }
                                                                        } else if (cls2 == String.class) {
                                                                            int i9 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                                            int i10 = SerializerFeature.WriteMapNullValue.mask;
                                                                            int i11 = i9 | i10;
                                                                            if (zIsWriteAsArray || (iOf & i11) != 0 || (i11 & serializeWriter.features) != 0) {
                                                                                if ((iOf & i9) != 0 || ((i9 & serializeWriter.features) != 0 && (iOf & i10) == 0)) {
                                                                                    objProcessValue = "";
                                                                                }
                                                                            }
                                                                        } else if (Number.class.isAssignableFrom(cls2)) {
                                                                            int i12 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                                            int i13 = SerializerFeature.WriteMapNullValue.mask;
                                                                            int i14 = i12 | i13;
                                                                            if (zIsWriteAsArray || (iOf & i14) != 0 || (i14 & serializeWriter.features) != 0) {
                                                                                if ((iOf & i12) != 0) {
                                                                                    objProcessValue = 0;
                                                                                } else if ((i12 & serializeWriter.features) != 0 && (iOf & i13) == 0) {
                                                                                    objProcessValue = 0;
                                                                                }
                                                                            }
                                                                        } else if (Collection.class.isAssignableFrom(cls2)) {
                                                                            int i15 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                                            int i16 = SerializerFeature.WriteMapNullValue.mask;
                                                                            int i17 = i15 | i16;
                                                                            if (zIsWriteAsArray || (iOf & i17) != 0 || (i17 & serializeWriter.features) != 0) {
                                                                                if ((iOf & i15) != 0) {
                                                                                    objProcessValue = Collections.emptyList();
                                                                                } else if ((i15 & serializeWriter.features) != 0 && (iOf & i16) == 0) {
                                                                                    objProcessValue = Collections.emptyList();
                                                                                }
                                                                            }
                                                                        } else if (!zIsWriteAsArray && !fieldSerializer2.writeNull) {
                                                                            SerializerFeature serializerFeature2 = SerializerFeature.WriteMapNullValue;
                                                                            if (serializeWriter.isEnabled(serializerFeature2.mask) || (iOf & serializerFeature2.mask) != 0) {
                                                                            }
                                                                        }
                                                                        if (objProcessValue == null) {
                                                                            if (z7) {
                                                                                if (!fieldInfo2.unwrapped || !(objProcessValue instanceof Map) || ((Map) objProcessValue).size() != 0) {
                                                                                    serializeWriter.write(44);
                                                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                                        jSONSerializer.println();
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (strProcessKey != str2) {
                                                                                if (!zIsWriteAsArray) {
                                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                                }
                                                                                jSONSerializer.write(objProcessValue);
                                                                            } else if (propertyValueDirect != objProcessValue) {
                                                                                if (!zIsWriteAsArray) {
                                                                                    fieldSerializer2.writePrefix(jSONSerializer);
                                                                                }
                                                                                jSONSerializer.write(objProcessValue);
                                                                            } else if (!zIsWriteAsArray) {
                                                                                boolean zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                                boolean z9 = !(cls2.isPrimitive() || cls2.getName().startsWith("java.")) || cls2 == Object.class;
                                                                                if (!zIsEnabled && fieldInfo2.unwrapped && (zIsAssignableFrom || z9)) {
                                                                                    c3 = 0;
                                                                                } else if (z8) {
                                                                                    char[] cArr = fieldInfo2.name_chars;
                                                                                    c3 = 0;
                                                                                    serializeWriter.write(cArr, 0, cArr.length);
                                                                                } else {
                                                                                    c3 = 0;
                                                                                    fieldSerializer2.writePrefix(jSONSerializer);
                                                                                }
                                                                                if (zIsWriteAsArray) {
                                                                                    fieldSerializer2.writeValue(jSONSerializer, objProcessValue);
                                                                                } else {
                                                                                    JSONField annotation2 = fieldInfo2.getAnnotation();
                                                                                    if (cls2 == String.class && (annotation2 == null || annotation2.serializeUsing() == Void.class)) {
                                                                                        if (objProcessValue == null) {
                                                                                            int iOf2 = fieldSerializer2.features;
                                                                                            JSONType jSONType2 = this.beanInfo.jsonType;
                                                                                            if (jSONType2 != null) {
                                                                                                iOf2 |= SerializerFeature.of(jSONType2.serialzeFeatures());
                                                                                            }
                                                                                            int i18 = serializeWriter.features;
                                                                                            int i19 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                                                            if (((i18 & i19) == 0 || (SerializerFeature.WriteMapNullValue.mask & iOf2) != 0) && (iOf2 & i19) == 0) {
                                                                                                serializeWriter.writeNull();
                                                                                            } else {
                                                                                                serializeWriter.writeString("");
                                                                                            }
                                                                                        } else {
                                                                                            String str5 = (String) objProcessValue;
                                                                                            if (zIsEnabled4) {
                                                                                                serializeWriter.writeStringWithSingleQuote(str5);
                                                                                            } else {
                                                                                                serializeWriter.writeStringWithDoubleQuote(str5, c3);
                                                                                            }
                                                                                        }
                                                                                    } else if (fieldInfo2.unwrapped && (objProcessValue instanceof Map) && ((Map) objProcessValue).size() == 0) {
                                                                                        fieldSerializer = fieldSerializer3;
                                                                                        z7 = false;
                                                                                    } else {
                                                                                        fieldSerializer2.writeValue(jSONSerializer, objProcessValue);
                                                                                    }
                                                                                }
                                                                                if (fieldInfo2.unwrapped || !(objProcessValue instanceof Map)) {
                                                                                    z4 = false;
                                                                                    if (z4) {
                                                                                        fieldSerializer = fieldSerializer3;
                                                                                    } else {
                                                                                        fieldSerializer = fieldSerializer3;
                                                                                        z7 = true;
                                                                                    }
                                                                                } else {
                                                                                    Map map = (Map) objProcessValue;
                                                                                    if (map.size() != 0) {
                                                                                        if (!jSONSerializer.isEnabled(SerializerFeature.WriteMapNullValue)) {
                                                                                            Iterator it = map.values().iterator();
                                                                                            while (true) {
                                                                                                if (!it.hasNext()) {
                                                                                                    z5 = false;
                                                                                                    break;
                                                                                                } else if (it.next() != null) {
                                                                                                    z5 = true;
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                            if (!z5) {
                                                                                            }
                                                                                            if (z4) {
                                                                                            }
                                                                                        }
                                                                                        z4 = false;
                                                                                        if (z4) {
                                                                                        }
                                                                                    }
                                                                                    z4 = true;
                                                                                    if (z4) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (fieldInfo2.unwrapped) {
                                                                                z4 = false;
                                                                                if (z4) {
                                                                                }
                                                                            }
                                                                        } else if (!serializeWriter.notWriteDefaultValue) {
                                                                            int i20 = fieldInfo2.serialzeFeatures;
                                                                            int i21 = SerializerFeature.NotWriteDefaultValue.mask;
                                                                            if ((i20 & i21) != 0 || (this.beanInfo.features & i21) != 0) {
                                                                                Class<?> cls3 = fieldInfo2.fieldClass;
                                                                                if ((cls3 != Byte.TYPE || !(objProcessValue instanceof Byte) || ((Byte) objProcessValue).byteValue() != 0) && ((cls3 != Short.TYPE || !(objProcessValue instanceof Short) || ((Short) objProcessValue).shortValue() != 0) && ((cls3 != Integer.TYPE || !(objProcessValue instanceof Integer) || ((Integer) objProcessValue).intValue() != 0) && ((cls3 != Long.TYPE || !(objProcessValue instanceof Long) || ((Long) objProcessValue).longValue() != 0) && ((cls3 != Float.TYPE || !(objProcessValue instanceof Float) || ((Float) objProcessValue).floatValue() != 0.0f) && ((cls3 != Double.TYPE || !(objProcessValue instanceof Double) || ((Double) objProcessValue).doubleValue() != 0.0d) && (cls3 != Boolean.TYPE || !(objProcessValue instanceof Boolean) || ((Boolean) objProcessValue).booleanValue()))))))) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (objProcessValue == null) {
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    serialContext = serialContext2;
                                                                }
                                                            } catch (Exception e6) {
                                                                e = e6;
                                                                fieldSerializer = fieldSerializer3;
                                                                serialContext = serialContext2;
                                                                fieldSerializer2 = fieldSerializer;
                                                                String str422 = "write javaBean error, fastjson version 1.2.75, class " + obj.getClass().getName();
                                                                if (obj2 == null) {
                                                                    str422 = str422 + ", fieldName : " + obj2;
                                                                } else if (fieldSerializer2 != null && (fieldInfo = fieldSerializer2.fieldInfo) != null) {
                                                                    if (fieldInfo.method != null) {
                                                                        str422 = str422 + ", method : " + fieldInfo.method.getName();
                                                                    } else {
                                                                        str422 = str422 + ", fieldName : " + fieldSerializer2.fieldInfo.name;
                                                                    }
                                                                }
                                                                if (e.getMessage() != null) {
                                                                    str422 = str422 + ", " + e.getMessage();
                                                                }
                                                                cause = e instanceof InvocationTargetException ? e.getCause() : null;
                                                                if (cause == null) {
                                                                    e = cause;
                                                                }
                                                                throw new JSONException(str422, e);
                                                            }
                                                        }
                                                        fieldSerializer = fieldSerializer3;
                                                    }
                                                    if (apply(jSONSerializer, obj3, str2, propertyValueDirect)) {
                                                    }
                                                    fieldSerializer = fieldSerializer3;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                }
                                                propertyValueDirect = null;
                                            }
                                        }
                                        i5 = i2 + 1;
                                        obj3 = obj;
                                        type2 = type;
                                        fieldSerializerArr = fieldSerializerArr2;
                                        c5 = c2;
                                        serialContext4 = serialContext2;
                                    } catch (Exception e8) {
                                        e = e8;
                                        serialContext = serialContext5;
                                        fieldSerializer2 = fieldSerializer;
                                        String str4222 = "write javaBean error, fastjson version 1.2.75, class " + obj.getClass().getName();
                                        if (obj2 == null) {
                                        }
                                        if (e.getMessage() != null) {
                                        }
                                        if (e instanceof InvocationTargetException) {
                                        }
                                        if (cause == null) {
                                        }
                                        throw new JSONException(str4222, e);
                                    }
                                }
                            } catch (Exception e9) {
                                e = e9;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            serialContext = serialContext5;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        serialContext = serialContext4;
                    }
                } catch (Exception e11) {
                    e = e11;
                    serialContext = serialContext4;
                }
            }
            char c7 = c5;
            serialContext2 = serialContext4;
            FieldSerializer[] fieldSerializerArr3 = fieldSerializerArr;
            try {
                writeAfter(jSONSerializer, obj, z7 ? ',' : (char) 0);
                if (fieldSerializerArr3.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                    jSONSerializer.decrementIdent();
                    jSONSerializer.println();
                }
                if (!z) {
                    serializeWriter.append(c7);
                }
                jSONSerializer.context = serialContext2;
                return;
            } catch (Exception e12) {
                e = e12;
                serialContext = serialContext2;
                fieldSerializer2 = fieldSerializer;
                String str42222 = "write javaBean error, fastjson version 1.2.75, class " + obj.getClass().getName();
                if (obj2 == null) {
                }
                if (e.getMessage() != null) {
                }
                if (e instanceof InvocationTargetException) {
                }
                if (cause == null) {
                }
                throw new JSONException(str42222, e);
            }
        }
        jSONSerializer.context = serialContext;
        throw th;
    }

    public JavaBeanSerializer(Class<?> cls, Map<String, String> map) {
        this(TypeUtils.buildBeanInfo(cls, map, null));
    }

    public JavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) {
        FieldSerializer[] fieldSerializerArr;
        boolean z;
        this.beanInfo = serializeBeanInfo;
        this.sortedGetters = new FieldSerializer[serializeBeanInfo.sortedFields.length];
        int i = 0;
        while (true) {
            fieldSerializerArr = this.sortedGetters;
            if (i >= fieldSerializerArr.length) {
                break;
            }
            fieldSerializerArr[i] = new FieldSerializer(serializeBeanInfo.beanType, serializeBeanInfo.sortedFields[i]);
            i++;
        }
        FieldInfo[] fieldInfoArr = serializeBeanInfo.fields;
        if (fieldInfoArr == serializeBeanInfo.sortedFields) {
            this.getters = fieldSerializerArr;
        } else {
            this.getters = new FieldSerializer[fieldInfoArr.length];
            int i2 = 0;
            while (true) {
                if (i2 >= this.getters.length) {
                    z = false;
                    break;
                }
                FieldSerializer fieldSerializer = getFieldSerializer(serializeBeanInfo.fields[i2].name);
                if (fieldSerializer == null) {
                    z = true;
                    break;
                } else {
                    this.getters[i2] = fieldSerializer;
                    i2++;
                }
            }
            if (z) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                System.arraycopy(fieldSerializerArr2, 0, this.getters, 0, fieldSerializerArr2.length);
            }
        }
        JSONType jSONType = serializeBeanInfo.jsonType;
        if (jSONType != null) {
            for (Class<? extends SerializeFilter> cls : jSONType.serialzeFilters()) {
                try {
                    addFilter(cls.getConstructor(new Class[0]).newInstance(new Object[0]));
                } catch (Exception unused) {
                }
            }
        }
    }

    public FieldSerializer getFieldSerializer(long j) {
        PropertyNamingStrategy[] propertyNamingStrategyArrValues;
        int iBinarySearch;
        if (this.hashArray == null) {
            propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            long[] jArr = new long[this.sortedGetters.length * propertyNamingStrategyArrValues.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr = this.sortedGetters;
                if (i >= fieldSerializerArr.length) {
                    break;
                }
                String str = fieldSerializerArr[i].fieldInfo.name;
                jArr[i2] = TypeUtils.fnv1a_64(str);
                i2++;
                for (PropertyNamingStrategy propertyNamingStrategy : propertyNamingStrategyArrValues) {
                    String strTranslate = propertyNamingStrategy.translate(str);
                    if (!str.equals(strTranslate)) {
                        jArr[i2] = TypeUtils.fnv1a_64(strTranslate);
                        i2++;
                    }
                }
                i++;
            }
            Arrays.sort(jArr, 0, i2);
            this.hashArray = new long[i2];
            System.arraycopy(jArr, 0, this.hashArray, 0, i2);
        } else {
            propertyNamingStrategyArrValues = null;
        }
        int iBinarySearch2 = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch2 < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            if (propertyNamingStrategyArrValues == null) {
                propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            }
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            int i3 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                if (i3 >= fieldSerializerArr2.length) {
                    break;
                }
                String str2 = fieldSerializerArr2[i3].fieldInfo.name;
                int iBinarySearch3 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(str2));
                if (iBinarySearch3 >= 0) {
                    sArr[iBinarySearch3] = (short) i3;
                }
                for (PropertyNamingStrategy propertyNamingStrategy2 : propertyNamingStrategyArrValues) {
                    String strTranslate2 = propertyNamingStrategy2.translate(str2);
                    if (!str2.equals(strTranslate2) && (iBinarySearch = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(strTranslate2))) >= 0) {
                        sArr[iBinarySearch] = (short) i3;
                    }
                }
                i3++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch2];
        if (s != -1) {
            return this.sortedGetters[s];
        }
        return null;
    }

    public Object getFieldValue(Object obj, String str, long j, boolean z) {
        FieldSerializer fieldSerializer = getFieldSerializer(j);
        if (fieldSerializer == null) {
            if (z) {
                throw new JSONException(a.a("field not found. ", str));
            }
            return null;
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException(a.a("getFieldValue error.", str), e);
        } catch (InvocationTargetException e2) {
            throw new JSONException(a.a("getFieldValue error.", str), e2);
        }
    }
}
