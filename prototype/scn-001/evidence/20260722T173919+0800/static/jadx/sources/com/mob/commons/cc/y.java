package com.mob.commons.cc;

import com.litepal_n.parser.LitePalParser;
import com.mob.commons.cc.x;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f13412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13413c;
    public String d;
    public String e;
    public String f;
    public int g;
    public String h;
    public int i;
    public int j;
    public int k;
    public String l;
    public Object[] m;
    public String n;
    public String[] o;
    public String p;
    public Object q;
    public int r;
    public int s;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public s f13415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<Object> f13416c;
        public boolean d;
        public boolean e;
        public ArrayList<y> f;
        public ArrayList<Object> g;

        public Object a() {
            return this.f13415b.a();
        }

        public Object b(String str) {
            return this.f13415b.a(str);
        }

        public void a(Object obj) {
            this.f13415b.a(obj);
        }

        public void b(String str, Object obj) {
            this.f13415b.a(str, obj);
        }

        public Class<?> a(String str) {
            return this.f13415b.b(str);
        }

        public void a(String str, Class<?> cls) {
            this.f13415b.a(str, cls);
        }

        public void a(String str, Object obj) {
            this.f13415b.b(str, obj);
        }
    }

    public y(int i) {
        this.f13411a = i;
    }

    public void a(x.a aVar) throws Throwable {
        int i = 0;
        switch (this.f13411a) {
            case 1:
                this.h = (String) aVar.b();
                aVar.a();
                break;
            case 2:
                this.q = aVar.b();
                break;
            case 3:
                this.h = (String) aVar.b();
                break;
            case 4:
                this.k = ((Integer) aVar.b()).intValue();
                break;
            case 5:
                this.k = ((Integer) aVar.b()).intValue();
                break;
            case 6:
                this.s = ((Integer) aVar.b()).intValue();
                break;
            case 7:
                this.r = ((Integer) aVar.b()).intValue();
                break;
            case 9:
                this.h = (String) aVar.b();
                break;
            case 10:
                this.d = (String) aVar.b();
                this.e = (String) aVar.b();
                break;
            case 11:
                this.l = (String) aVar.b();
                break;
            case 12:
                this.p = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 13:
                this.n = (String) aVar.b();
                this.l = (String) aVar.b();
                break;
            case 14:
                this.n = (String) aVar.b();
                this.p = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 16:
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 17:
                this.n = (String) aVar.b();
                break;
            case 18:
                this.n = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 19:
                this.h = (String) aVar.b();
                break;
            case 20:
                this.f = (String) aVar.b();
                break;
            case 21:
                this.f = (String) aVar.b();
                int iIntValue = ((Integer) aVar.b()).intValue();
                this.g = iIntValue;
                this.g = iIntValue + aVar.c();
                break;
            case 22:
                this.f = (String) aVar.b();
                int iIntValue2 = ((Integer) aVar.b()).intValue();
                this.g = iIntValue2;
                this.g = iIntValue2 + aVar.c();
                break;
            case 24:
                this.l = (String) aVar.b();
                break;
            case 26:
                this.n = (String) aVar.b();
                this.l = (String) aVar.b();
                break;
            case 27:
                this.n = (String) aVar.b();
                break;
            case 29:
                this.h = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                int iIntValue3 = ((Integer) aVar.b()).intValue();
                this.j = iIntValue3;
                this.j = iIntValue3 + aVar.c();
                break;
            case 31:
                this.h = (String) aVar.b();
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 32:
                this.i = ((Integer) aVar.b()).intValue();
                break;
            case 35:
                this.d = (String) aVar.b();
                this.e = (String) aVar.b();
                break;
            case 36:
                int iIntValue4 = ((Integer) aVar.b()).intValue();
                this.o = new String[iIntValue4];
                while (i < iIntValue4) {
                    this.o[i] = (String) aVar.b();
                    aVar.a();
                    i++;
                }
                break;
            case 37:
                int iIntValue5 = ((Integer) aVar.b()).intValue();
                this.m = new Object[iIntValue5];
                while (i < iIntValue5) {
                    this.m[i] = aVar.b();
                    i++;
                }
                break;
            case 38:
                int iIntValue6 = ((Integer) aVar.b()).intValue();
                this.o = new String[iIntValue6];
                while (i < iIntValue6) {
                    this.o[i] = (String) aVar.b();
                    i++;
                }
                break;
        }
    }

    void b(Object obj, s sVar) throws Throwable {
        Field declaredField;
        Object objA = sVar.a();
        if (obj instanceof Map) {
            ((Map) obj).put(this.l, objA);
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(this.l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                declaredField.set(obj, objA);
                return;
            }
        }
        y yVar = new y(12);
        yVar.f13412b = this.f13412b;
        yVar.f13413c = this.f13413c;
        yVar.p = "set" + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        yVar.i = 1;
        yVar.a(obj, new Object[]{objA}, sVar);
    }

    public y() {
    }

    void b(Class<?> cls, s sVar) throws Throwable {
        Field declaredField;
        Object objA = sVar.a();
        while (cls != null) {
            try {
                declaredField = cls.getDeclaredField(this.l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                declaredField.set(null, objA);
                return;
            }
            cls = cls.getSuperclass();
        }
        y yVar = new y(14);
        yVar.f13412b = this.f13412b;
        yVar.f13413c = this.f13413c;
        yVar.n = this.n;
        yVar.p = "set" + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        yVar.i = 1;
        yVar.a(cls, new Object[]{objA}, sVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0a5b  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0a87 A[LOOP:13: B:427:0x0a84->B:429:0x0a87, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x0a94  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.mob.commons.cc.y.a r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3918
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.cc.y.a(com.mob.commons.cc.y$a):void");
    }

    void a(Object obj, s sVar) throws Throwable {
        Field declaredField;
        if (obj instanceof Map) {
            sVar.a(((Map) obj).get(this.l));
            return;
        }
        if (com.mob.commons.s.a("006gfe>ej1ih").equals(this.l) && obj.getClass().isArray()) {
            sVar.a(Integer.valueOf(Array.getLength(obj)));
            return;
        }
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                declaredField = superclass.getDeclaredField(this.l);
            } catch (Throwable unused) {
                declaredField = null;
            }
            if (declaredField != null && !Modifier.isStatic(declaredField.getModifiers())) {
                declaredField.setAccessible(true);
                sVar.a(declaredField.get(obj));
                return;
            }
        }
        y yVar = new y(12);
        yVar.f13412b = this.f13412b;
        yVar.f13413c = this.f13413c;
        yVar.p = com.mob.commons.s.a("0039ej>fi") + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
        yVar.i = 0;
        yVar.a(obj, new Object[0], sVar);
    }

    void a(Class<?> cls, s sVar) throws Throwable {
        Field declaredField;
        while (true) {
            if (cls != null) {
                if (LitePalParser.ATTR_CLASS.equals(this.l)) {
                    sVar.a(cls);
                    return;
                }
                if (cls.equals(x.class) && com.mob.commons.s.a("007+ddGfAdjfididk'e").equals(this.l)) {
                    sVar.a((Object) 70);
                    return;
                }
                if (cls.isEnum()) {
                    Object[] enumConstants = cls.getEnumConstants();
                    if (enumConstants != null) {
                        for (Object obj : enumConstants) {
                            if (((Enum) obj).name().equals(this.l)) {
                                sVar.a(obj);
                                return;
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    try {
                        declaredField = cls.getDeclaredField(this.l);
                    } catch (Throwable unused) {
                        declaredField = null;
                    }
                    if (declaredField != null && Modifier.isStatic(declaredField.getModifiers())) {
                        declaredField.setAccessible(true);
                        sVar.a(declaredField.get(null));
                        return;
                    }
                    cls = cls.getSuperclass();
                }
            } else {
                y yVar = new y(14);
                yVar.f13412b = this.f13412b;
                yVar.f13413c = this.f13413c;
                yVar.n = this.n;
                yVar.p = com.mob.commons.s.a("003Qej(fi") + Character.toUpperCase(this.l.charAt(0)) + this.l.substring(1);
                yVar.i = 1;
                yVar.a(cls, new Object[0], sVar);
                return;
            }
        }
    }

    void a(Class<?> cls, Object[] objArr, s sVar) throws Throwable {
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] zArrA;
        Map map;
        Object obj;
        List arrayList;
        Class<?> superclass = cls;
        if ("new".equals(this.p)) {
            if (List.class.isAssignableFrom(superclass) && objArr.length == 1 && (obj = objArr[0]) != null && obj.getClass().isArray()) {
                int length = Array.getLength(objArr[0]);
                if (superclass.equals(List.class)) {
                    arrayList = new ArrayList(length);
                } else {
                    arrayList = (List) cls.newInstance();
                }
                for (int i = 0; i < length; i++) {
                    arrayList.add(Array.get(objArr[0], i));
                }
                sVar.a(arrayList);
                return;
            }
            if (Map.class.isAssignableFrom(superclass) && objArr.length == 1 && objArr[0] != null) {
                if (superclass.equals(Map.class)) {
                    map = new HashMap();
                } else {
                    map = (Map) cls.newInstance();
                }
                Object obj2 = objArr[0];
                if (obj2 instanceof Map) {
                    map.putAll((Map) obj2);
                } else {
                    Class<?> cls2 = Class.forName("org.json.JSONObject");
                    a(map, a(objArr[0], cls2), cls2, Class.forName("org.json.JSONArray"));
                }
                sVar.a(map);
                return;
            }
            if (superclass.equals(aa.class)) {
                if (objArr.length == 2) {
                    sVar.a(new aa((Number) objArr[0], (Number) objArr[1], null));
                    return;
                }
                if (objArr.length == 3) {
                    sVar.a(new aa((Number) objArr[0], (Number) objArr[1], (Number) objArr[2]));
                    return;
                }
                throw new NoSuchMethodException("method name: new at line: " + this.f13412b + "(" + this.f13413c + ")");
            }
            boolean[][] zArr2 = new boolean[2][];
            Constructor constructorA = sVar.g().a(superclass, objArr, zArr2);
            if (constructorA != null) {
                Object[] objArrA = !zArr2[1][0] ? sVar.g().a(sVar, constructorA.getParameterTypes(), objArr, zArr2[0]) : objArr;
                constructorA.setAccessible(true);
                sVar.a(constructorA.newInstance(objArrA));
                return;
            }
            for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
                Class<?>[] parameterTypes2 = constructor.getParameterTypes();
                boolean[] zArr3 = new boolean[1];
                boolean[] zArrA2 = sVar.g().a(parameterTypes2, objArr, zArr3);
                if (zArrA2 != null) {
                    Object[] objArrA2 = !zArr3[0] ? sVar.g().a(sVar, parameterTypes2, objArr, zArrA2) : objArr;
                    constructor.setAccessible(true);
                    sVar.a(constructor.newInstance(objArrA2));
                    return;
                }
            }
            throw new NoSuchMethodException("method name: new at line: " + this.f13412b + "(" + this.f13413c + ")");
        }
        if ("fromJson".equals(this.p) && Map.class.isAssignableFrom(superclass) && objArr.length == 1 && objArr[0] != null) {
            this.p = "new";
            a(cls, objArr, sVar);
            return;
        }
        if (superclass.equals(Array.class)) {
            if (this.p.equals(com.mob.commons.s.a("011ef%fgeeAeTfi8idecf")) && objArr.length == 2) {
                Object obj3 = objArr[1];
                if (obj3 instanceof Integer) {
                    sVar.a(Array.newInstance((Class<?>) objArr[0], ((Integer) obj3).intValue()));
                    return;
                }
            }
            if ("copy".equals(this.p)) {
                int i2 = this.i;
                if (i2 == 5) {
                    System.arraycopy(objArr[0], Integer.parseInt(String.valueOf(objArr[1])), objArr[2], Integer.parseInt(String.valueOf(objArr[3])), Integer.parseInt(String.valueOf(objArr[44])));
                    return;
                }
                if (i2 == 2) {
                    Object obj4 = objArr[0];
                    System.arraycopy(obj4, 0, objArr[1], 0, Math.min(Array.getLength(obj4), Array.getLength(objArr[1])));
                    return;
                }
                throw new NoSuchMethodException("method name: copy at line: " + this.f13412b + "(" + this.f13413c + ")");
            }
        } else if ("quit".equals(this.p) && superclass.equals(x.class)) {
            sVar.e();
            return;
        }
        if (sVar.g().a((Object) null, cls, this.p, objArr, sVar)) {
            return;
        }
        for (Class<?> superclass2 = superclass; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
            boolean[][] zArr4 = new boolean[2][];
            Method methodA = sVar.g().a(superclass2, this.p, true, objArr, zArr4);
            if (methodA != null) {
                Object[] objArrA3 = !zArr4[1][0] ? sVar.g().a(sVar, methodA.getParameterTypes(), objArr, zArr4[0]) : objArr;
                methodA.setAccessible(true);
                if (methodA.getReturnType() == Void.TYPE) {
                    methodA.invoke(null, objArrA3);
                    return;
                } else {
                    sVar.a(methodA.invoke(null, objArrA3));
                    return;
                }
            }
        }
        while (superclass != null) {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method.getName().equals(this.p) && Modifier.isStatic(method.getModifiers()) && (zArrA = sVar.g().a((parameterTypes = method.getParameterTypes()), objArr, (zArr = new boolean[1]))) != null) {
                    Object[] objArrA4 = !zArr[0] ? sVar.g().a(sVar, parameterTypes, objArr, zArrA) : objArr;
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(null, objArrA4);
                        return;
                    } else {
                        sVar.a(method.invoke(null, objArrA4));
                        return;
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.f13412b + "(" + this.f13413c + ")");
    }

    private Object a(Object obj, Class<?> cls) throws Throwable {
        if (obj instanceof ByteArrayOutputStream) {
            return a(((ByteArrayOutputStream) obj).toByteArray(), cls);
        }
        if (obj instanceof byte[]) {
            return a(new String((byte[]) obj, "utf-8"), cls);
        }
        if (!(obj instanceof StringBuffer) && !(obj instanceof StringBuilder)) {
            if (obj instanceof String) {
                return cls.getConstructor(String.class).newInstance(obj);
            }
            if (obj.getClass().equals(cls)) {
                return obj;
            }
            throw new ClassCastException("Failed to cast " + obj + " to be " + cls.getName() + " at line: " + this.f13412b + "(" + this.f13413c + ")");
        }
        return a(obj.toString(), cls);
    }

    private void a(Map map, Object obj, Class<?> cls, Class<?> cls2) throws Throwable {
        Field declaredField = cls.getDeclaredField("nameValuePairs");
        declaredField.setAccessible(true);
        Map map2 = (Map) declaredField.get(obj);
        Field declaredField2 = cls.getDeclaredField("NULL");
        declaredField2.setAccessible(true);
        Object obj2 = declaredField2.get(null);
        for (Map.Entry entry : map2.entrySet()) {
            map.put(entry.getKey(), a(entry.getValue(), obj2, cls, cls2));
        }
    }

    private Object a(Object obj, Object obj2, Class<?> cls, Class<?> cls2) throws Throwable {
        if (obj == null || obj2.equals(obj)) {
            return null;
        }
        if (obj.getClass().equals(cls)) {
            HashMap map = new HashMap();
            a((Map) map, obj, cls, cls2);
            return map;
        }
        if (!obj.getClass().equals(cls2)) {
            return obj;
        }
        Field declaredField = cls2.getDeclaredField("values");
        declaredField.setAccessible(true);
        List list = (List) declaredField.get(obj);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next(), obj2, cls, cls2));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:268:0x0532  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void a(java.lang.Object r18, java.lang.Object[] r19, com.mob.commons.cc.s r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mob.commons.cc.y.a(java.lang.Object, java.lang.Object[], com.mob.commons.cc.s):void");
    }

    private String a(InputStream inputStream) throws Throwable {
        if (inputStream == null) {
            return null;
        }
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance(com.mob.commons.s.a("003+hcflhi"));
        int i = inputStream.read(bArr);
        while (i != -1) {
            messageDigest.update(bArr, 0, i);
            i = inputStream.read(bArr);
        }
        return a(messageDigest.digest());
    }

    private String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return stringBuffer.toString();
    }
}
