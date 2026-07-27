package xyz.adscope.common.json.util;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.json.inter.JsonNode;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class JsonResolver {

    public static abstract class TypeToken<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<? super T> f28021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Type f28022b;

        protected TypeToken() {
            Type superclassTypeParameter = getSuperclassTypeParameter(getClass());
            this.f28022b = superclassTypeParameter;
            this.f28021a = (Class<? super T>) getRawType(superclassTypeParameter);
        }

        public static Type getInterfacesTypeParameter(Class<?> cls, Class<?> cls2) {
            for (Type type : cls.getGenericInterfaces()) {
                if ((type instanceof ParameterizedType) && cls2.isAssignableFrom(getRawType(type))) {
                    return ((ParameterizedType) type).getActualTypeArguments()[0];
                }
            }
            return null;
        }

        public static Type getSuperclassTypeParameter(Class<?> cls) {
            Type genericSuperclass = cls.getGenericSuperclass();
            if (genericSuperclass instanceof Class) {
                throw new RuntimeException("Missing type parameter.");
            }
            return ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0];
        }

        public Class<?> getRawType() {
            return this.f28021a;
        }

        public Type getType() {
            return this.f28022b;
        }

        public static Class<?> getRawType(Type type) {
            if (type instanceof Class) {
                return (Class) type;
            }
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                if (rawType instanceof Class) {
                    return (Class) rawType;
                }
                throw new IllegalArgumentException();
            }
            if (type instanceof GenericArrayType) {
                return Array.newInstance(getRawType(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            }
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                return getRawType(((WildcardType) type).getUpperBounds()[0]);
            }
            throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
        }
    }

    private static String a(Object obj) throws JSONException {
        Object obj2;
        JSONObject jSONObject = new JSONObject();
        for (Field field : a(obj.getClass())) {
            if (!Modifier.isPublic(field.getModifiers())) {
                field.setAccessible(true);
            }
            JsonNode jsonNode = (JsonNode) field.getAnnotation(JsonNode.class);
            if (jsonNode != null && (obj2 = field.get(obj)) != null) {
                String strKey = jsonNode.key();
                Class<?> type = field.getType();
                if (isBasicType(type)) {
                    if (jSONObject.has(strKey)) {
                        LogUtil.d("JSON::", "class[" + field.getDeclaringClass().getSimpleName() + "] declares multiple JSON fields named name[" + strKey + "]..");
                    } else {
                        jSONObject.put(strKey, obj2);
                    }
                } else if (List.class.isAssignableFrom(type)) {
                    JSONArray jSONArray = new JSONArray();
                    for (Object obj3 : (List) obj2) {
                        if (isBasicType(obj3.getClass())) {
                            jSONArray.put(obj3);
                        } else {
                            jSONArray.put(new JSONObject(toJson(obj3)));
                        }
                    }
                    jSONObject.put(strKey, jSONArray);
                } else if (type.isArray()) {
                    JSONArray jSONArray2 = new JSONArray();
                    for (Object obj4 : (Object[]) obj2) {
                        if (isBasicType(obj4.getClass())) {
                            jSONArray2.put(obj4);
                        } else {
                            jSONArray2.put(new JSONObject(toJson(obj4)));
                        }
                    }
                    jSONObject.put(strKey, jSONArray2);
                } else {
                    jSONObject.put(strKey, new JSONObject(toJson(obj2)));
                }
            }
        }
        return jSONObject.toString();
    }

    public static <T> T fromJson(String str, Type type) {
        if (type instanceof Class) {
            return (T) a(new JSONObject(str), TypeToken.getRawType(type));
        }
        if (type instanceof ParameterizedType) {
            return (T) a(new JSONArray(str), TypeToken.getRawType(type), type);
        }
        if (type instanceof GenericArrayType) {
            return (T) a(new JSONArray(str), TypeToken.getRawType(type));
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    public static boolean isBasicType(Class<?> cls) {
        if (cls.isPrimitive() || String.class.isAssignableFrom(cls)) {
            return true;
        }
        return isWrapType(cls);
    }

    public static boolean isWrapType(Class<?> cls) {
        return ((Class) cls.getField("TYPE").get(null)).isPrimitive();
    }

    public static String toJson(Object obj) {
        return toJson(obj, obj.getClass());
    }

    public static String toJson(Object obj, Class<?> cls) {
        if (isBasicType(cls)) {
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
            return a(obj);
        }
        JSONArray jSONArray2 = new JSONArray();
        for (Object obj2 : (Object[]) obj) {
            jSONArray2.put(new JSONObject(toJson(obj2)));
        }
        return jSONArray2.toString();
    }

    public static <T> T fromJson(String str, Class<T> cls) {
        return (T) a(new JSONObject(str), cls);
    }

    private static <T> T a(JSONObject jSONObject, Class<T> cls) throws IllegalAccessException, InstantiationException {
        T tNewInstance = cls.newInstance();
        for (Field field : a((Class<?>) cls)) {
            if (!Modifier.isPublic(field.getModifiers())) {
                field.setAccessible(true);
            }
            try {
                a(tNewInstance, field, jSONObject);
            } catch (JSONException e) {
                LogUtil.e(CommonConstants.TAG, "e : " + e);
            }
        }
        return tNewInstance;
    }

    private static void a(Object obj, Field field, JSONObject jSONObject) throws JSONException, IllegalAccessException {
        JsonNode jsonNode = (JsonNode) field.getAnnotation(JsonNode.class);
        if (jsonNode != null) {
            String strKey = jsonNode.key();
            if (jSONObject.has(strKey)) {
                Class<?> type = field.getType();
                if (isBasicType(type)) {
                    Object obj2 = jSONObject.get(strKey);
                    jSONObject.remove(strKey);
                    try {
                        if (!isWrapType(type) && !String.class.isAssignableFrom(type)) {
                            field.set(obj, obj2);
                        } else {
                            field.set(obj, type.getConstructor(String.class).newInstance(obj2.toString()));
                        }
                        return;
                    } catch (Exception unused) {
                        throw new JSONException("invalid value[" + obj2 + "] for field[" + field.getName() + "]; valueClass[" + obj2.getClass() + "]; annotationName[" + strKey + "]");
                    }
                }
                Object obj3 = jSONObject.get(strKey);
                if (obj3 == null || obj3.equals(null)) {
                    return;
                }
                if (List.class.isAssignableFrom(type)) {
                    field.set(obj, a(jSONObject.getJSONArray(strKey), type, field.getGenericType()));
                } else if (type.isArray()) {
                    field.set(obj, a(jSONObject.getJSONArray(strKey), type));
                } else {
                    field.set(obj, a(jSONObject.getJSONObject(strKey), type));
                }
            }
        }
    }

    private static List<Object> a(JSONArray jSONArray, Class<?> cls, Type type) {
        if (jSONArray == null || !(type instanceof ParameterizedType)) {
            return null;
        }
        if (cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            cls = ArrayList.class;
        }
        List<Object> list = (List) cls.newInstance();
        Class cls2 = (Class) ((ParameterizedType) type).getActualTypeArguments()[0];
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (isBasicType(cls2)) {
                list.add(jSONArray.get(i));
            } else {
                list.add(a(jSONArray.getJSONObject(i), cls2));
            }
        }
        return list;
    }

    private static Object a(JSONArray jSONArray, Class<?> cls) throws JSONException, IllegalAccessException, InstantiationException {
        Object objA;
        Class<?> componentType = cls.getComponentType();
        int length = jSONArray.length();
        Object objNewInstance = Array.newInstance(componentType, length);
        for (int i = 0; i < length; i++) {
            if (isBasicType(componentType)) {
                objA = jSONArray.get(i);
            } else {
                objA = a(jSONArray.getJSONObject(i), componentType);
            }
            Array.set(objNewInstance, i, objA);
        }
        return objNewInstance;
    }

    private static List<Field> a(Class<?> cls) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, cls.getDeclaredFields());
        a(arrayList, cls);
        return arrayList;
    }

    private static void a(List<Field> list, Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            Field[] declaredFields = superclass.getDeclaredFields();
            if (declaredFields.length > 0) {
                Collections.addAll(list, declaredFields);
                a(list, superclass);
            }
        }
    }
}
