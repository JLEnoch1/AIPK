package com.icinfo.fastjson.parser.deserializer;

import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONException;
import com.icinfo.fastjson.JSONObject;
import com.icinfo.fastjson.parser.DefaultJSONParser;
import com.icinfo.fastjson.parser.Feature;
import com.icinfo.fastjson.parser.JSONLexer;
import com.icinfo.fastjson.parser.ParseContext;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public class MapDeserializer extends ContextObjectDeserializer {
    public static MapDeserializer instance = new MapDeserializer();

    public static Map parseMap(DefaultJSONParser defaultJSONParser, Map<String, Object> map, Type type, Object obj) {
        return parseMap(defaultJSONParser, map, type, obj, 0);
    }

    public Map<Object, Object> createMap(Type type) {
        return createMap(type, JSON.DEFAULT_GENERATE_FEATURE);
    }

    @Override // com.icinfo.fastjson.parser.deserializer.ContextObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, String str, int i) {
        if (type == JSONObject.class && defaultJSONParser.getFieldTypeResolver() == null) {
            return (T) defaultJSONParser.parseObject();
        }
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() == 8) {
            jSONLexer.nextToken(16);
            return null;
        }
        boolean z = (type instanceof Class) && "java.util.Collections$UnmodifiableMap".equals(((Class) type).getName());
        Map<Object, Object> mapCreateMap = (jSONLexer.getFeatures() & Feature.OrderedField.mask) != 0 ? createMap(type, jSONLexer.getFeatures()) : createMap(type);
        ParseContext context = defaultJSONParser.getContext();
        try {
            defaultJSONParser.setContext(context, mapCreateMap, obj);
            Map map = (T) deserialze(defaultJSONParser, type, obj, mapCreateMap, i);
            if (z) {
                map = (T) Collections.unmodifiableMap(map);
            }
            return (T) map;
        } finally {
            defaultJSONParser.setContext(context);
        }
    }

    @Override // com.icinfo.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x01da, code lost:
    
        return r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0199 A[Catch: all -> 0x0202, TRY_ENTER, TryCatch #0 {all -> 0x0202, blocks: (B:18:0x0066, B:22:0x0079, B:26:0x008e, B:51:0x0123, B:53:0x0136, B:55:0x013e, B:57:0x0144, B:61:0x0163, B:63:0x016b, B:65:0x0174, B:68:0x017b, B:70:0x0188, B:72:0x018c, B:73:0x018f, B:60:0x015b, B:76:0x0199, B:78:0x019e, B:79:0x01a1, B:81:0x01a9, B:83:0x01b1, B:89:0x01cc, B:82:0x01ad, B:29:0x00a1, B:30:0x00b9, B:33:0x00be, B:38:0x00d1, B:40:0x00d9, B:43:0x00eb, B:44:0x0103, B:45:0x0104, B:46:0x0109, B:47:0x010a, B:49:0x0112, B:95:0x01db, B:96:0x01fb, B:97:0x01fc, B:98:0x0201), top: B:102:0x0066 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map parseMap(com.icinfo.fastjson.parser.DefaultJSONParser r10, java.util.Map<java.lang.String, java.lang.Object> r11, java.lang.reflect.Type r12, java.lang.Object r13, int r14) {
        /*
            Method dump skipped, instruction units count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.icinfo.fastjson.parser.deserializer.MapDeserializer.parseMap(com.icinfo.fastjson.parser.DefaultJSONParser, java.util.Map, java.lang.reflect.Type, java.lang.Object, int):java.util.Map");
    }

    public Map<Object, Object> createMap(Type type, int i) {
        if (type == Properties.class) {
            return new Properties();
        }
        if (type == Hashtable.class) {
            return new Hashtable();
        }
        if (type == IdentityHashMap.class) {
            return new IdentityHashMap();
        }
        if (type == SortedMap.class || type == TreeMap.class) {
            return new TreeMap();
        }
        if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
            return new ConcurrentHashMap();
        }
        if (type == Map.class) {
            return (Feature.OrderedField.mask & i) != 0 ? new LinkedHashMap() : new HashMap();
        }
        if (type == HashMap.class) {
            return new HashMap();
        }
        if (type == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            return EnumMap.class.equals(rawType) ? new EnumMap((Class) parameterizedType.getActualTypeArguments()[0]) : createMap(rawType, i);
        }
        Class cls = (Class) type;
        if (cls.isInterface()) {
            throw new JSONException("unsupport type " + type);
        }
        if ("java.util.Collections$UnmodifiableMap".equals(cls.getName())) {
            return new HashMap();
        }
        try {
            return (Map) cls.newInstance();
        } catch (Exception e) {
            throw new JSONException("unsupport type " + type, e);
        }
    }

    public Object deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, Map map) {
        return deserialze(defaultJSONParser, type, obj, map, 0);
    }

    public Object deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, Map map, int i) {
        Type type2;
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type type3 = parameterizedType.getActualTypeArguments()[0];
            if (map.getClass().getName().equals("org.springframework.util.LinkedMultiValueMap")) {
                type2 = List.class;
            } else {
                type2 = parameterizedType.getActualTypeArguments()[1];
            }
            if (String.class == type3) {
                return parseMap(defaultJSONParser, (Map<String, Object>) map, type2, obj, i);
            }
            return parseMap(defaultJSONParser, (Map<Object, Object>) map, type3, type2, obj);
        }
        return defaultJSONParser.parseObject(map, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac A[Catch: all -> 0x0189, TRY_LEAVE, TryCatch #0 {all -> 0x0189, blocks: (B:10:0x0045, B:12:0x004d, B:15:0x0054, B:17:0x005c, B:19:0x0062, B:21:0x006a, B:23:0x0073, B:25:0x007f, B:35:0x00a3, B:37:0x00ac, B:40:0x00b3, B:41:0x00ba, B:27:0x0085, B:30:0x008e, B:33:0x0094, B:34:0x0097, B:42:0x00bb, B:43:0x00d9, B:44:0x00da, B:46:0x00e0, B:48:0x00e6, B:50:0x00f2, B:52:0x00fa, B:54:0x0106, B:57:0x010d, B:58:0x0114, B:60:0x011a, B:62:0x011e, B:64:0x0146, B:66:0x014e, B:68:0x0165, B:69:0x016e, B:70:0x0188, B:63:0x0142), top: B:74:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3 A[Catch: all -> 0x0189, TRY_ENTER, TryCatch #0 {all -> 0x0189, blocks: (B:10:0x0045, B:12:0x004d, B:15:0x0054, B:17:0x005c, B:19:0x0062, B:21:0x006a, B:23:0x0073, B:25:0x007f, B:35:0x00a3, B:37:0x00ac, B:40:0x00b3, B:41:0x00ba, B:27:0x0085, B:30:0x008e, B:33:0x0094, B:34:0x0097, B:42:0x00bb, B:43:0x00d9, B:44:0x00da, B:46:0x00e0, B:48:0x00e6, B:50:0x00f2, B:52:0x00fa, B:54:0x0106, B:57:0x010d, B:58:0x0114, B:60:0x011a, B:62:0x011e, B:64:0x0146, B:66:0x014e, B:68:0x0165, B:69:0x016e, B:70:0x0188, B:63:0x0142), top: B:74:0x0045 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object parseMap(com.icinfo.fastjson.parser.DefaultJSONParser r9, java.util.Map<java.lang.Object, java.lang.Object> r10, java.lang.reflect.Type r11, java.lang.reflect.Type r12, java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.icinfo.fastjson.parser.deserializer.MapDeserializer.parseMap(com.icinfo.fastjson.parser.DefaultJSONParser, java.util.Map, java.lang.reflect.Type, java.lang.reflect.Type, java.lang.Object):java.lang.Object");
    }
}
