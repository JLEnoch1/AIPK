package xyz.adscope.common.json.util;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class JsonUtil {
    private static void a(JSONObject jSONObject, Object obj, Field field) {
        try {
            Class<?> type = field.getType();
            String name = field.getName();
            Object obj2 = field.get(obj);
            if (obj2 == null || obj2.equals(null)) {
                return;
            }
            if (TypeUtil.isBasicType(type)) {
                if (jSONObject.has(name)) {
                    return;
                }
                jSONObject.put(name, obj2);
                return;
            }
            if (List.class.isAssignableFrom(type)) {
                JSONArray jSONArray = new JSONArray();
                for (Object obj3 : (List) obj2) {
                    if (TypeUtil.isBasicType(obj3.getClass())) {
                        jSONArray.put(obj3);
                    } else if (obj3 instanceof JSONObject) {
                        jSONArray.put(obj3);
                    } else {
                        jSONArray.put(new JSONObject(toJson(obj3)));
                    }
                }
                jSONObject.put(name, jSONArray);
                return;
            }
            if (!type.isArray()) {
                if (!JSONObject.class.isAssignableFrom(type)) {
                    jSONObject.put(name, new JSONObject(toJson(obj2)));
                    return;
                }
                if (obj2 instanceof JSONObject) {
                    jSONObject.put(name, obj2);
                    LogUtil.i("JsonUtil", "valueJsonObject " + obj2);
                    return;
                }
                return;
            }
            JSONArray jSONArray2 = new JSONArray();
            for (Object obj4 : (Object[]) obj2) {
                if (TypeUtil.isBasicType(obj4.getClass())) {
                    jSONArray2.put(obj4);
                } else if (obj4 instanceof JSONObject) {
                    jSONArray2.put(obj4);
                } else {
                    jSONArray2.put(new JSONObject(toJson(obj4)));
                }
            }
            jSONObject.put(name, jSONArray2);
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
        }
    }

    public static String addEscapeChar(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt != '\\') {
                sb.append(cCharAt);
            } else {
                sb.append("\\\\");
            }
        }
        return ((Object) sb) + "";
    }

    public static <T> T fromJson(String str, Class<T> cls) {
        return (T) fromJson(new JSONObject(str), cls);
    }

    public static Object jsonArrayToArray(JSONArray jSONArray, Class<?> cls) throws JSONException, IllegalAccessException, InstantiationException {
        try {
            Class<?> componentType = cls.getComponentType();
            int length = jSONArray.length();
            Object objNewInstance = Array.newInstance(componentType, length);
            for (int i = 0; i < length; i++) {
                Array.set(objNewInstance, i, TypeUtil.isBasicType(componentType) ? jSONArray.get(i) : fromJson(jSONArray.getJSONObject(i), componentType));
            }
            return objNewInstance;
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    public static List<Object> jsonArrayToList(JSONArray jSONArray, Class<?> cls, Type type) {
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                if (type instanceof ParameterizedType) {
                    if (cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
                        cls = ArrayList.class;
                    }
                    List<Object> list = (List) cls.newInstance();
                    Class cls2 = (Class) ((ParameterizedType) type).getActualTypeArguments()[0];
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        if (TypeUtil.isBasicType(cls2)) {
                            list.add(jSONArray.get(i));
                        } else {
                            list.add(fromJson(jSONArray.getJSONObject(i), cls2));
                        }
                    }
                    return list;
                }
            } catch (Exception e) {
                LogUtil.e(CommonConstants.TAG, "e : " + e);
            }
        }
        return null;
    }

    public static String objectToJson(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            List<Field> allFields = FieldUtil.getAllFields(obj.getClass());
            if (allFields != null && allFields.size() > 0) {
                for (Field field : allFields) {
                    if (!Modifier.isPublic(field.getModifiers()) && field.getModifiers() == 2) {
                        field.setAccessible(true);
                    }
                    a(jSONObject, obj, field);
                }
            }
            return jSONObject.toString();
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    public static JSONObject objectToJsonObject(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            List<Field> allFields = FieldUtil.getAllFields(obj.getClass());
            if (allFields != null && allFields.size() > 0) {
                for (Field field : allFields) {
                    if (!Modifier.isPublic(field.getModifiers()) && field.getModifiers() == 2) {
                        field.setAccessible(true);
                    }
                    a(jSONObject, obj, field);
                }
            }
            return jSONObject;
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    public static String toJson(Object obj) {
        if (obj == null) {
            return "";
        }
        try {
            Class<?> cls = obj.getClass();
            if (TypeUtil.isBasicType(cls)) {
                return obj.toString();
            }
            if (List.class.isAssignableFrom(cls)) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(new JSONObject(toJson(it.next())));
                }
                return jSONArray.toString();
            }
            if (!cls.isArray()) {
                return objectToJson(obj);
            }
            JSONArray jSONArray2 = new JSONArray();
            for (Object obj2 : (Object[]) obj) {
                jSONArray2.put(new JSONObject(toJson(obj2)));
            }
            return jSONArray2.toString();
        } catch (JSONException e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return "";
        }
    }

    public static <T> T fromJson(JSONObject jSONObject, Class<T> cls) throws IllegalAccessException, InstantiationException {
        try {
            T tNewInstance = cls.newInstance();
            List<Field> allFields = FieldUtil.getAllFields(cls);
            if (allFields != null && allFields.size() > 0) {
                for (Field field : allFields) {
                    if (!Modifier.isPublic(field.getModifiers())) {
                        field.setAccessible(true);
                    }
                    FieldUtil.fillField(jSONObject, tNewInstance, field);
                }
            }
            return tNewInstance;
        } catch (IllegalAccessException e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        } catch (InstantiationException e2) {
            LogUtil.e(CommonConstants.TAG, "e : " + e2);
            return null;
        }
    }
}
