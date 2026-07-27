package com.icinfo.fastjson.serializer;

import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONObject;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class MapSerializer extends SerializeFilterable implements ObjectSerializer {
    public static MapSerializer instance = new MapSerializer();
    private static final int NON_STRINGKEY_AS_STRING = SerializerFeature.of(new SerializerFeature[]{SerializerFeature.BrowserCompatible, SerializerFeature.WriteNonStringKeyAsString, SerializerFeature.BrowserSecure});

    @Override // com.icinfo.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0158 A[Catch: all -> 0x0316, TryCatch #1 {all -> 0x0316, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:43:0x0083, B:45:0x0094, B:46:0x00a4, B:48:0x00aa, B:50:0x00bc, B:53:0x00c4, B:56:0x00c9, B:58:0x00d3, B:60:0x00d7, B:63:0x00e2, B:66:0x00f0, B:68:0x00f4, B:71:0x00fc, B:74:0x0101, B:76:0x010b, B:78:0x010f, B:81:0x011a, B:84:0x0124, B:86:0x0128, B:89:0x0130, B:92:0x0135, B:94:0x013f, B:96:0x0143, B:99:0x014e, B:102:0x0158, B:104:0x015c, B:107:0x0164, B:110:0x0169, B:112:0x0173, B:114:0x0177, B:117:0x0183, B:120:0x018e, B:122:0x0192, B:125:0x019a, B:128:0x019f, B:130:0x01a9, B:132:0x01ad, B:133:0x01b6, B:134:0x01bc, B:136:0x01c0, B:139:0x01c8, B:142:0x01cd, B:144:0x01d7, B:146:0x01db, B:147:0x01e4, B:150:0x01ed, B:153:0x01f2, B:155:0x01f6, B:161:0x0200, B:166:0x0240, B:169:0x0252, B:171:0x0258, B:173:0x025d, B:174:0x0260, B:176:0x0268, B:177:0x026b, B:190:0x029a, B:192:0x02a7, B:194:0x02af, B:196:0x02b6, B:198:0x02c0, B:200:0x02c4, B:202:0x02c8, B:204:0x02d3, B:206:0x02d9, B:207:0x02e7, B:179:0x0271, B:180:0x0274, B:182:0x027c, B:187:0x0290, B:188:0x0293, B:184:0x0284, B:186:0x0288, B:163:0x0225, B:38:0x0078), top: B:222:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0022 A[PHI: r1
      0x0022: PHI (r1v66 java.util.Map<java.lang.String, java.lang.Object>) = 
      (r1v2 java.util.Map<java.lang.String, java.lang.Object>)
      (r1v2 java.util.Map<java.lang.String, java.lang.Object>)
      (r1v2 java.util.Map<java.lang.String, java.lang.Object>)
      (r1v1 java.util.Map<java.lang.String, java.lang.Object>)
     binds: [B:16:0x0030, B:18:0x0034, B:21:0x003d, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0258 A[Catch: all -> 0x0316, TryCatch #1 {all -> 0x0316, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:43:0x0083, B:45:0x0094, B:46:0x00a4, B:48:0x00aa, B:50:0x00bc, B:53:0x00c4, B:56:0x00c9, B:58:0x00d3, B:60:0x00d7, B:63:0x00e2, B:66:0x00f0, B:68:0x00f4, B:71:0x00fc, B:74:0x0101, B:76:0x010b, B:78:0x010f, B:81:0x011a, B:84:0x0124, B:86:0x0128, B:89:0x0130, B:92:0x0135, B:94:0x013f, B:96:0x0143, B:99:0x014e, B:102:0x0158, B:104:0x015c, B:107:0x0164, B:110:0x0169, B:112:0x0173, B:114:0x0177, B:117:0x0183, B:120:0x018e, B:122:0x0192, B:125:0x019a, B:128:0x019f, B:130:0x01a9, B:132:0x01ad, B:133:0x01b6, B:134:0x01bc, B:136:0x01c0, B:139:0x01c8, B:142:0x01cd, B:144:0x01d7, B:146:0x01db, B:147:0x01e4, B:150:0x01ed, B:153:0x01f2, B:155:0x01f6, B:161:0x0200, B:166:0x0240, B:169:0x0252, B:171:0x0258, B:173:0x025d, B:174:0x0260, B:176:0x0268, B:177:0x026b, B:190:0x029a, B:192:0x02a7, B:194:0x02af, B:196:0x02b6, B:198:0x02c0, B:200:0x02c4, B:202:0x02c8, B:204:0x02d3, B:206:0x02d9, B:207:0x02e7, B:179:0x0271, B:180:0x0274, B:182:0x027c, B:187:0x0290, B:188:0x0293, B:184:0x0284, B:186:0x0288, B:163:0x0225, B:38:0x0078), top: B:222:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x029a A[Catch: all -> 0x0316, TryCatch #1 {all -> 0x0316, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:43:0x0083, B:45:0x0094, B:46:0x00a4, B:48:0x00aa, B:50:0x00bc, B:53:0x00c4, B:56:0x00c9, B:58:0x00d3, B:60:0x00d7, B:63:0x00e2, B:66:0x00f0, B:68:0x00f4, B:71:0x00fc, B:74:0x0101, B:76:0x010b, B:78:0x010f, B:81:0x011a, B:84:0x0124, B:86:0x0128, B:89:0x0130, B:92:0x0135, B:94:0x013f, B:96:0x0143, B:99:0x014e, B:102:0x0158, B:104:0x015c, B:107:0x0164, B:110:0x0169, B:112:0x0173, B:114:0x0177, B:117:0x0183, B:120:0x018e, B:122:0x0192, B:125:0x019a, B:128:0x019f, B:130:0x01a9, B:132:0x01ad, B:133:0x01b6, B:134:0x01bc, B:136:0x01c0, B:139:0x01c8, B:142:0x01cd, B:144:0x01d7, B:146:0x01db, B:147:0x01e4, B:150:0x01ed, B:153:0x01f2, B:155:0x01f6, B:161:0x0200, B:166:0x0240, B:169:0x0252, B:171:0x0258, B:173:0x025d, B:174:0x0260, B:176:0x0268, B:177:0x026b, B:190:0x029a, B:192:0x02a7, B:194:0x02af, B:196:0x02b6, B:198:0x02c0, B:200:0x02c4, B:202:0x02c8, B:204:0x02d3, B:206:0x02d9, B:207:0x02e7, B:179:0x0271, B:180:0x0274, B:182:0x027c, B:187:0x0290, B:188:0x0293, B:184:0x0284, B:186:0x0288, B:163:0x0225, B:38:0x0078), top: B:222:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02a7 A[Catch: all -> 0x0316, TryCatch #1 {all -> 0x0316, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:43:0x0083, B:45:0x0094, B:46:0x00a4, B:48:0x00aa, B:50:0x00bc, B:53:0x00c4, B:56:0x00c9, B:58:0x00d3, B:60:0x00d7, B:63:0x00e2, B:66:0x00f0, B:68:0x00f4, B:71:0x00fc, B:74:0x0101, B:76:0x010b, B:78:0x010f, B:81:0x011a, B:84:0x0124, B:86:0x0128, B:89:0x0130, B:92:0x0135, B:94:0x013f, B:96:0x0143, B:99:0x014e, B:102:0x0158, B:104:0x015c, B:107:0x0164, B:110:0x0169, B:112:0x0173, B:114:0x0177, B:117:0x0183, B:120:0x018e, B:122:0x0192, B:125:0x019a, B:128:0x019f, B:130:0x01a9, B:132:0x01ad, B:133:0x01b6, B:134:0x01bc, B:136:0x01c0, B:139:0x01c8, B:142:0x01cd, B:144:0x01d7, B:146:0x01db, B:147:0x01e4, B:150:0x01ed, B:153:0x01f2, B:155:0x01f6, B:161:0x0200, B:166:0x0240, B:169:0x0252, B:171:0x0258, B:173:0x025d, B:174:0x0260, B:176:0x0268, B:177:0x026b, B:190:0x029a, B:192:0x02a7, B:194:0x02af, B:196:0x02b6, B:198:0x02c0, B:200:0x02c4, B:202:0x02c8, B:204:0x02d3, B:206:0x02d9, B:207:0x02e7, B:179:0x0271, B:180:0x0274, B:182:0x027c, B:187:0x0290, B:188:0x0293, B:184:0x0284, B:186:0x0288, B:163:0x0225, B:38:0x0078), top: B:222:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f0 A[Catch: all -> 0x0316, TryCatch #1 {all -> 0x0316, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:43:0x0083, B:45:0x0094, B:46:0x00a4, B:48:0x00aa, B:50:0x00bc, B:53:0x00c4, B:56:0x00c9, B:58:0x00d3, B:60:0x00d7, B:63:0x00e2, B:66:0x00f0, B:68:0x00f4, B:71:0x00fc, B:74:0x0101, B:76:0x010b, B:78:0x010f, B:81:0x011a, B:84:0x0124, B:86:0x0128, B:89:0x0130, B:92:0x0135, B:94:0x013f, B:96:0x0143, B:99:0x014e, B:102:0x0158, B:104:0x015c, B:107:0x0164, B:110:0x0169, B:112:0x0173, B:114:0x0177, B:117:0x0183, B:120:0x018e, B:122:0x0192, B:125:0x019a, B:128:0x019f, B:130:0x01a9, B:132:0x01ad, B:133:0x01b6, B:134:0x01bc, B:136:0x01c0, B:139:0x01c8, B:142:0x01cd, B:144:0x01d7, B:146:0x01db, B:147:0x01e4, B:150:0x01ed, B:153:0x01f2, B:155:0x01f6, B:161:0x0200, B:166:0x0240, B:169:0x0252, B:171:0x0258, B:173:0x025d, B:174:0x0260, B:176:0x0268, B:177:0x026b, B:190:0x029a, B:192:0x02a7, B:194:0x02af, B:196:0x02b6, B:198:0x02c0, B:200:0x02c4, B:202:0x02c8, B:204:0x02d3, B:206:0x02d9, B:207:0x02e7, B:179:0x0271, B:180:0x0274, B:182:0x027c, B:187:0x0290, B:188:0x0293, B:184:0x0284, B:186:0x0288, B:163:0x0225, B:38:0x0078), top: B:222:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0124 A[Catch: all -> 0x0316, TryCatch #1 {all -> 0x0316, blocks: (B:29:0x0055, B:30:0x0058, B:32:0x0064, B:43:0x0083, B:45:0x0094, B:46:0x00a4, B:48:0x00aa, B:50:0x00bc, B:53:0x00c4, B:56:0x00c9, B:58:0x00d3, B:60:0x00d7, B:63:0x00e2, B:66:0x00f0, B:68:0x00f4, B:71:0x00fc, B:74:0x0101, B:76:0x010b, B:78:0x010f, B:81:0x011a, B:84:0x0124, B:86:0x0128, B:89:0x0130, B:92:0x0135, B:94:0x013f, B:96:0x0143, B:99:0x014e, B:102:0x0158, B:104:0x015c, B:107:0x0164, B:110:0x0169, B:112:0x0173, B:114:0x0177, B:117:0x0183, B:120:0x018e, B:122:0x0192, B:125:0x019a, B:128:0x019f, B:130:0x01a9, B:132:0x01ad, B:133:0x01b6, B:134:0x01bc, B:136:0x01c0, B:139:0x01c8, B:142:0x01cd, B:144:0x01d7, B:146:0x01db, B:147:0x01e4, B:150:0x01ed, B:153:0x01f2, B:155:0x01f6, B:161:0x0200, B:166:0x0240, B:169:0x0252, B:171:0x0258, B:173:0x025d, B:174:0x0260, B:176:0x0268, B:177:0x026b, B:190:0x029a, B:192:0x02a7, B:194:0x02af, B:196:0x02b6, B:198:0x02c0, B:200:0x02c4, B:202:0x02c8, B:204:0x02d3, B:206:0x02d9, B:207:0x02e7, B:179:0x0271, B:180:0x0274, B:182:0x027c, B:187:0x0290, B:188:0x0293, B:184:0x0284, B:186:0x0288, B:163:0x0225, B:38:0x0078), top: B:222:0x0055 }] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) {
        Map<String, Object> treeMap;
        boolean z2;
        String str;
        Class<?> cls;
        boolean z3;
        Object objProcessValue;
        Object obj3;
        ?? r0;
        Class<?> cls2;
        Object obj4 = obj;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj4 == null) {
            serializeWriter.writeNull();
            return;
        }
        Map<String, Object> innerMap = (Map) obj4;
        int i2 = SerializerFeature.MapSortField.mask;
        if ((serializeWriter.features & i2) != 0 || (i2 & i) != 0) {
            if (innerMap instanceof JSONObject) {
                innerMap = ((JSONObject) innerMap).getInnerMap();
            }
            if ((innerMap instanceof SortedMap) || (innerMap instanceof LinkedHashMap)) {
                treeMap = innerMap;
            } else {
                try {
                    treeMap = new TreeMap(innerMap);
                } catch (Exception unused) {
                    treeMap = innerMap;
                }
            }
        }
        if (jSONSerializer.containsReference(obj)) {
            jSONSerializer.writeReference(obj);
            return;
        }
        SerialContext serialContext = jSONSerializer.context;
        jSONSerializer.setContext(serialContext, obj4, obj2, 0);
        if (!z) {
            try {
                serializeWriter.write(123);
            } catch (Throwable th) {
                jSONSerializer.context = serialContext;
                throw th;
            }
        }
        jSONSerializer.incrementIndent();
        if (serializeWriter.isEnabled(SerializerFeature.WriteClassName)) {
            String str2 = jSONSerializer.config.typeKey;
            Class<?> cls3 = treeMap.getClass();
            if ((cls3 == JSONObject.class || cls3 == HashMap.class || cls3 == LinkedHashMap.class) && treeMap.containsKey(str2)) {
                z2 = true;
            } else {
                serializeWriter.writeFieldName(str2);
                serializeWriter.writeString(obj.getClass().getName());
                z2 = false;
            }
        }
        boolean z4 = z2;
        Class<?> cls4 = null;
        ObjectSerializer objectWriter = null;
        for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
            Object value = entry.getValue();
            String key = entry.getKey();
            List<PropertyPreFilter> list = jSONSerializer.propertyPreFilters;
            if (list == null || list.size() <= 0) {
                List<PropertyPreFilter> list2 = this.propertyPreFilters;
                if (list2 == null || list2.size() <= 0) {
                    List<PropertyFilter> list3 = jSONSerializer.propertyFilters;
                    if (list3 == null || list3.size() <= 0) {
                        List<PropertyFilter> list4 = this.propertyFilters;
                        if (list4 != null && list4.size() > 0) {
                            if (key == null || (key instanceof String)) {
                                if (!apply(jSONSerializer, obj4, key, value)) {
                                    cls = cls4;
                                    obj4 = obj;
                                    cls4 = cls;
                                }
                            } else if ((key.getClass().isPrimitive() || (key instanceof Number)) && !apply(jSONSerializer, obj4, JSON.toJSONString(key), value)) {
                                cls = cls4;
                                obj4 = obj;
                                cls4 = cls;
                            }
                        }
                        List<NameFilter> list5 = jSONSerializer.nameFilters;
                        if (list5 != null && list5.size() > 0) {
                            if (key == null || (key instanceof String)) {
                                key = processKey(jSONSerializer, obj4, key, value);
                            } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                key = processKey(jSONSerializer, obj4, JSON.toJSONString(key), value);
                            }
                        }
                        List<NameFilter> list6 = this.nameFilters;
                        if (list6 != null && list6.size() > 0) {
                            if (key == null || (key instanceof String)) {
                                key = processKey(jSONSerializer, obj4, key, value);
                            } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                key = processKey(jSONSerializer, obj4, JSON.toJSONString(key), value);
                            }
                        }
                        String str3 = key;
                        if (str3 == null || (str3 instanceof String)) {
                            str = str3;
                            cls = cls4;
                            z3 = true;
                            objProcessValue = processValue(jSONSerializer, null, obj, str, value, i);
                        } else if ((str3 instanceof Map) || (str3 instanceof Collection)) {
                            str = str3;
                            cls = cls4;
                            r0 = 1;
                            obj3 = value;
                            if (obj3 == null || SerializerFeature.isEnabled(serializeWriter.features, i, SerializerFeature.WriteMapNullValue)) {
                                if (str instanceof String) {
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if ((serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING) || SerializerFeature.isEnabled(i, SerializerFeature.WriteNonStringKeyAsString)) && !(str instanceof Enum)) {
                                        jSONSerializer.write(JSON.toJSONString(str));
                                    } else {
                                        jSONSerializer.write((Object) str);
                                    }
                                    serializeWriter.write(58);
                                } else {
                                    String str4 = str;
                                    if (!z4) {
                                        serializeWriter.write(44);
                                    }
                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                        jSONSerializer.println();
                                    }
                                    serializeWriter.writeFieldName(str4, r0);
                                }
                                if (obj3 != null) {
                                    serializeWriter.writeNull();
                                    obj4 = obj;
                                    cls4 = cls;
                                } else {
                                    Class<?> cls5 = obj3.getClass();
                                    Class<?> cls6 = cls;
                                    if (cls5 != cls6) {
                                        objectWriter = jSONSerializer.getObjectWriter(cls5);
                                        cls2 = cls5;
                                    } else {
                                        cls2 = cls6;
                                    }
                                    ObjectSerializer objectSerializer = objectWriter;
                                    if (!SerializerFeature.isEnabled(i, SerializerFeature.WriteClassName) || !(objectSerializer instanceof JavaBeanSerializer)) {
                                        objectWriter = objectSerializer;
                                        objectWriter.write(jSONSerializer, obj3, str, null, i);
                                    } else if (type instanceof ParameterizedType) {
                                        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                        Type type2 = actualTypeArguments.length == 2 ? actualTypeArguments[r0] : null;
                                        objectWriter = objectSerializer;
                                        ((JavaBeanSerializer) objectSerializer).writeNoneASM(jSONSerializer, obj3, str, type2, i);
                                    }
                                    obj4 = obj;
                                    cls4 = cls2;
                                }
                                z4 = false;
                            } else {
                                obj4 = obj;
                                cls4 = cls;
                            }
                        } else {
                            str = str3;
                            cls = cls4;
                            z3 = true;
                            objProcessValue = processValue(jSONSerializer, null, obj, JSON.toJSONString(str3), value, i);
                        }
                        obj3 = objProcessValue;
                        r0 = z3;
                        if (obj3 == null) {
                        }
                        if (str instanceof String) {
                        }
                        if (obj3 != null) {
                        }
                        z4 = false;
                    } else if (key == null || (key instanceof String)) {
                        if (!apply(jSONSerializer, obj4, key, value)) {
                        }
                        cls = cls4;
                        obj4 = obj;
                        cls4 = cls;
                    } else {
                        if ((key.getClass().isPrimitive() || (key instanceof Number)) && !apply(jSONSerializer, obj4, JSON.toJSONString(key), value)) {
                        }
                        cls = cls4;
                        obj4 = obj;
                        cls4 = cls;
                    }
                } else if (key == null || (key instanceof String)) {
                    if (!applyName(jSONSerializer, obj4, key)) {
                    }
                    cls = cls4;
                    obj4 = obj;
                    cls4 = cls;
                } else {
                    if ((key.getClass().isPrimitive() || (key instanceof Number)) && !applyName(jSONSerializer, obj4, JSON.toJSONString(key))) {
                    }
                    cls = cls4;
                    obj4 = obj;
                    cls4 = cls;
                }
            } else if (key == null || (key instanceof String)) {
                if (!applyName(jSONSerializer, obj4, key)) {
                }
                cls = cls4;
                obj4 = obj;
                cls4 = cls;
            } else {
                if ((key.getClass().isPrimitive() || (key instanceof Number)) && !applyName(jSONSerializer, obj4, JSON.toJSONString(key))) {
                }
                cls = cls4;
                obj4 = obj;
                cls4 = cls;
            }
        }
        jSONSerializer.context = serialContext;
        jSONSerializer.decrementIdent();
        if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat) && treeMap.size() > 0) {
            jSONSerializer.println();
        }
        if (z) {
            return;
        }
        serializeWriter.write(125);
    }
}
