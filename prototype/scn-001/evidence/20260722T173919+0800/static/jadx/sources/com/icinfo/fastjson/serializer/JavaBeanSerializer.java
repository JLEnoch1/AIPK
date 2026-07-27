package com.icinfo.fastjson.serializer;

import com.bouncycastle.util.a;
import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.PropertyNamingStrategy;
import com.icinfo.fastjson.annotation.JSONType;
import com.icinfo.fastjson.util.FieldInfo;
import com.icinfo.fastjson.util.TypeUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public void write(com.icinfo.fastjson.serializer.JSONSerializer r33, java.lang.Object r34, java.lang.Object r35, java.lang.reflect.Type r36, int r37, boolean r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.icinfo.fastjson.serializer.JavaBeanSerializer.write(com.icinfo.fastjson.serializer.JSONSerializer, java.lang.Object, java.lang.Object, java.lang.reflect.Type, int, boolean):void");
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
