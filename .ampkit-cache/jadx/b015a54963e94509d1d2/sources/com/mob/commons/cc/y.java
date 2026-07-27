package com.mob.commons.cc;

import com.baidu.mapapi.http.HttpClient;
import com.litepal_n.parser.LitePalParser;
import com.mob.commons.cc.aa;
import com.mob.commons.cc.x;
import com.mob.commons.cc.z;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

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
    */
    public void a(a aVar) throws Throwable {
        Object bigInteger;
        Object objValueOf;
        InputStream byteArrayInputStream;
        boolean z;
        OutputStream fileOutputStream;
        int i;
        int length;
        int iIntValue;
        Object objSubstring;
        Object zVar;
        int i2 = 0;
        int i3 = 0;
        try {
            switch (this.f13411a) {
                case 1:
                    aVar.b(this.h, aVar.a());
                    return;
                case 2:
                    aVar.a(this.q);
                    return;
                case 3:
                    aVar.a(aVar.b(this.h));
                    return;
                case 4:
                    Object objA = aVar.a();
                    Object objA2 = aVar.a();
                    switch (this.k) {
                        case 12:
                            if (objA == null) {
                                if (objA2 == null) {
                                    aVar.a(Boolean.TRUE);
                                    return;
                                } else {
                                    aVar.a(Boolean.FALSE);
                                    return;
                                }
                            }
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) objA).doubleValue() == ((Number) objA2).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(objA.equals(objA2)));
                                return;
                            }
                        case 13:
                            if (objA == null) {
                                if (objA2 == null) {
                                    aVar.a(Boolean.FALSE);
                                    return;
                                } else {
                                    aVar.a(Boolean.TRUE);
                                    return;
                                }
                            }
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) objA).doubleValue() != ((Number) objA2).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(!objA.equals(objA2)));
                                return;
                            }
                        case 14:
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) objA).doubleValue() < ((Number) objA2).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(((Comparable) objA).compareTo(objA2) < 0));
                                return;
                            }
                        case 15:
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) objA).doubleValue() > ((Number) objA2).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(((Comparable) objA).compareTo(objA2) > 0));
                                return;
                            }
                        case 16:
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) objA).doubleValue() <= ((Number) objA2).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(((Comparable) objA).compareTo(objA2) <= 0));
                                return;
                            }
                        case 17:
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                aVar.a(Boolean.valueOf(((Number) objA).doubleValue() >= ((Number) objA2).doubleValue()));
                                return;
                            } else {
                                aVar.a(Boolean.valueOf(((Comparable) objA).compareTo(objA2) >= 0));
                                return;
                            }
                        case 18:
                            if (String.class.equals(objA2)) {
                                aVar.a(objA == null ? null : String.valueOf(objA));
                                return;
                            }
                            if (Number.class.equals(objA2)) {
                                String strValueOf = String.valueOf(objA);
                                if (strValueOf.contains(".")) {
                                    try {
                                        try {
                                            objValueOf = Float.valueOf(Float.parseFloat(strValueOf));
                                        } catch (Throwable unused) {
                                            objValueOf = Double.valueOf(Double.parseDouble(strValueOf));
                                        }
                                    } catch (Throwable unused2) {
                                        bigInteger = new BigDecimal(strValueOf);
                                        objValueOf = bigInteger;
                                    }
                                    break;
                                } else {
                                    try {
                                        try {
                                            objValueOf = Integer.valueOf(Integer.parseInt(strValueOf));
                                        } catch (Throwable unused3) {
                                            bigInteger = new BigInteger(strValueOf);
                                            objValueOf = bigInteger;
                                        }
                                    } catch (Throwable unused4) {
                                        objValueOf = Long.valueOf(Long.parseLong(strValueOf));
                                    }
                                    break;
                                }
                                aVar.a(objValueOf);
                                return;
                            }
                            if (!Double.class.equals(objA2) && !Double.TYPE.equals(objA2)) {
                                if (!Float.class.equals(objA2) && !Float.TYPE.equals(objA2)) {
                                    if (!Integer.class.equals(objA2) && !Integer.TYPE.equals(objA2)) {
                                        if (!Long.class.equals(objA2) && !Long.TYPE.equals(objA2)) {
                                            if (!Short.class.equals(objA2) && !Short.TYPE.equals(objA2)) {
                                                if (!Character.class.equals(objA2) && !Character.TYPE.equals(objA2)) {
                                                    if (!Byte.class.equals(objA2) && !Byte.TYPE.equals(objA2)) {
                                                        if (!Boolean.class.equals(objA2)) {
                                                            if (BigInteger.class.equals(objA2)) {
                                                                aVar.a(new BigInteger(String.valueOf(objA)));
                                                                return;
                                                            } else if (BigDecimal.class.equals(objA2)) {
                                                                aVar.a(new BigDecimal(String.valueOf(objA)));
                                                                return;
                                                            } else {
                                                                aVar.a(((Class) objA2).cast(objA));
                                                                return;
                                                            }
                                                        }
                                                        if (objA == null) {
                                                            aVar.a(Boolean.FALSE);
                                                            return;
                                                        }
                                                        if (objA instanceof Number) {
                                                            aVar.a(Boolean.valueOf(Double.valueOf(objA.toString()).doubleValue() == 0.0d));
                                                            return;
                                                        }
                                                        if (objA instanceof String) {
                                                            aVar.a(Boolean.valueOf(((String) objA).trim().toLowerCase().equals(com.mob.commons.s.a("004iDdjdg,f"))));
                                                            return;
                                                        } else if (objA instanceof Boolean) {
                                                            aVar.a(objA);
                                                            return;
                                                        } else {
                                                            aVar.a(Boolean.TRUE);
                                                            return;
                                                        }
                                                    }
                                                    aVar.a(Byte.valueOf(Double.valueOf(String.valueOf(objA)).byteValue()));
                                                    return;
                                                }
                                                if (objA instanceof Integer) {
                                                    aVar.a(Character.valueOf((char) ((Integer) objA).intValue()));
                                                    return;
                                                }
                                                if (objA instanceof Long) {
                                                    aVar.a(Character.valueOf((char) ((Long) objA).longValue()));
                                                    return;
                                                }
                                                if (objA instanceof Short) {
                                                    aVar.a(Character.valueOf((char) ((Short) objA).shortValue()));
                                                    return;
                                                }
                                                if (objA instanceof Byte) {
                                                    aVar.a(Character.valueOf((char) ((Byte) objA).byteValue()));
                                                    return;
                                                }
                                                if (objA instanceof Double) {
                                                    aVar.a(Character.valueOf((char) ((Double) objA).doubleValue()));
                                                    return;
                                                }
                                                if (objA instanceof Float) {
                                                    aVar.a(Character.valueOf((char) ((Float) objA).floatValue()));
                                                    return;
                                                }
                                                throw new RuntimeException("Bad operator at line: " + this.f13412b + "(" + this.f13413c + ")");
                                            }
                                            aVar.a(Short.valueOf(Double.valueOf(String.valueOf(objA)).shortValue()));
                                            return;
                                        }
                                        aVar.a(Long.valueOf(Double.valueOf(String.valueOf(objA)).longValue()));
                                        return;
                                    }
                                    aVar.a(Integer.valueOf(Double.valueOf(String.valueOf(objA)).intValue()));
                                    return;
                                }
                                aVar.a(Float.valueOf(Double.valueOf(String.valueOf(objA)).floatValue()));
                                return;
                            }
                            aVar.a(Double.valueOf(String.valueOf(objA)));
                            return;
                        case 19:
                            aVar.a(Boolean.valueOf(((Class) objA2).isInstance(objA)));
                            return;
                        case 20:
                            if (objA instanceof Collection) {
                                if (objA2 instanceof Collection) {
                                    ((Collection) objA).addAll((Collection) objA2);
                                    return;
                                } else {
                                    ((Collection) objA).add(objA2);
                                    return;
                                }
                            }
                            if ((objA instanceof Map) && (objA2 instanceof Map)) {
                                ((Map) objA).putAll((Map) objA2);
                                return;
                            }
                            if (objA2 instanceof String) {
                                byteArrayInputStream = new ByteArrayInputStream(((String) objA2).getBytes("utf-8"));
                            } else if (objA2 instanceof byte[]) {
                                byteArrayInputStream = new ByteArrayInputStream((byte[]) objA2);
                            } else if (objA2 instanceof File) {
                                byteArrayInputStream = new FileInputStream((File) objA2);
                            } else {
                                if (objA2 instanceof InputStream) {
                                    byteArrayInputStream = (InputStream) objA2;
                                    z = false;
                                    if (!(objA instanceof File)) {
                                        File file = (File) objA;
                                        if (!file.getParentFile().exists()) {
                                            file.getParentFile().mkdirs();
                                        }
                                        fileOutputStream = new FileOutputStream(file, true);
                                    } else if (objA instanceof OutputStream) {
                                        fileOutputStream = (OutputStream) objA;
                                        z = false;
                                    } else {
                                        throw new RuntimeException("Bad operator at line: " + this.f13412b + "(" + this.f13413c + ")");
                                    }
                                    byte[] bArr = new byte[1024];
                                    for (i = byteArrayInputStream.read(bArr); i != -1; i = byteArrayInputStream.read(bArr)) {
                                        fileOutputStream.write(bArr, 0, i);
                                    }
                                    fileOutputStream.flush();
                                    if (z) {
                                        byteArrayInputStream.close();
                                    }
                                    fileOutputStream.close();
                                    return;
                                }
                                if (objA2 instanceof Serializable) {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                    objectOutputStream.writeObject(objA2);
                                    objectOutputStream.flush();
                                    objectOutputStream.close();
                                    byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                } else {
                                    throw new RuntimeException("Bad operator at line: " + this.f13412b + "(" + this.f13413c + ")");
                                }
                            }
                            z = true;
                            if (!(objA instanceof File)) {
                            }
                            byte[] bArr2 = new byte[1024];
                            while (i != -1) {
                            }
                            fileOutputStream.flush();
                            if (z) {
                            }
                            fileOutputStream.close();
                            return;
                        case 21:
                            if (objA == null) {
                                objA = "null";
                            }
                            if (objA2 == null) {
                                objA2 = "null";
                            }
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                if (!(objA instanceof Double) && !(objA2 instanceof Double)) {
                                    if (!(objA instanceof Float) && !(objA2 instanceof Float)) {
                                        if (!(objA instanceof Long) && !(objA2 instanceof Long)) {
                                            if (!(objA instanceof Integer) && !(objA2 instanceof Integer)) {
                                                if (!(objA instanceof Short) && !(objA2 instanceof Short)) {
                                                    aVar.a(Integer.valueOf(((Number) objA).byteValue() + ((Number) objA2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.a(Integer.valueOf(((Number) objA).shortValue() + ((Number) objA2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.a(Integer.valueOf(((Number) objA).intValue() + ((Number) objA2).intValue()));
                                            return;
                                        }
                                        aVar.a(Long.valueOf(((Number) objA).longValue() + ((Number) objA2).longValue()));
                                        return;
                                    }
                                    aVar.a(Float.valueOf(((Number) objA).floatValue() + ((Number) objA2).floatValue()));
                                    return;
                                }
                                aVar.a(Double.valueOf(((Number) objA).doubleValue() + ((Number) objA2).doubleValue()));
                                return;
                            }
                            aVar.a(String.valueOf(objA) + String.valueOf(objA2));
                            return;
                        case 22:
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                if (!(objA instanceof Double) && !(objA2 instanceof Double)) {
                                    if (!(objA instanceof Float) && !(objA2 instanceof Float)) {
                                        if (!(objA instanceof Long) && !(objA2 instanceof Long)) {
                                            if (!(objA instanceof Integer) && !(objA2 instanceof Integer)) {
                                                if (!(objA instanceof Short) && !(objA2 instanceof Short)) {
                                                    aVar.a(Integer.valueOf(((Number) objA).byteValue() - ((Number) objA2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.a(Integer.valueOf(((Number) objA).shortValue() - ((Number) objA2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.a(Integer.valueOf(((Number) objA).intValue() - ((Number) objA2).intValue()));
                                            return;
                                        }
                                        aVar.a(Long.valueOf(((Number) objA).longValue() - ((Number) objA2).longValue()));
                                        return;
                                    }
                                    aVar.a(Float.valueOf(((Number) objA).floatValue() - ((Number) objA2).floatValue()));
                                    return;
                                }
                                aVar.a(Double.valueOf(((Number) objA).doubleValue() - ((Number) objA2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f13412b + "(" + this.f13413c + ")");
                        case 23:
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                if (!(objA instanceof Double) && !(objA2 instanceof Double)) {
                                    if (!(objA instanceof Float) && !(objA2 instanceof Float)) {
                                        if (!(objA instanceof Long) && !(objA2 instanceof Long)) {
                                            if (!(objA instanceof Integer) && !(objA2 instanceof Integer)) {
                                                if (!(objA instanceof Short) && !(objA2 instanceof Short)) {
                                                    aVar.a(Integer.valueOf(((Number) objA).byteValue() * ((Number) objA2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.a(Integer.valueOf(((Number) objA).shortValue() * ((Number) objA2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.a(Integer.valueOf(((Number) objA).intValue() * ((Number) objA2).intValue()));
                                            return;
                                        }
                                        aVar.a(Long.valueOf(((Number) objA).longValue() * ((Number) objA2).longValue()));
                                        return;
                                    }
                                    aVar.a(Float.valueOf(((Number) objA).floatValue() * ((Number) objA2).floatValue()));
                                    return;
                                }
                                aVar.a(Double.valueOf(((Number) objA).doubleValue() * ((Number) objA2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f13412b + "(" + this.f13413c + ")");
                        case 24:
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                if (!(objA instanceof Double) && !(objA2 instanceof Double)) {
                                    if (!(objA instanceof Float) && !(objA2 instanceof Float)) {
                                        if (!(objA instanceof Long) && !(objA2 instanceof Long)) {
                                            if (!(objA instanceof Integer) && !(objA2 instanceof Integer)) {
                                                if (!(objA instanceof Short) && !(objA2 instanceof Short)) {
                                                    aVar.a(Integer.valueOf(((Number) objA).byteValue() / ((Number) objA2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.a(Integer.valueOf(((Number) objA).shortValue() / ((Number) objA2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.a(Integer.valueOf(((Number) objA).intValue() / ((Number) objA2).intValue()));
                                            return;
                                        }
                                        aVar.a(Long.valueOf(((Number) objA).longValue() / ((Number) objA2).longValue()));
                                        return;
                                    }
                                    aVar.a(Float.valueOf(((Number) objA).floatValue() / ((Number) objA2).floatValue()));
                                    return;
                                }
                                aVar.a(Double.valueOf(((Number) objA).doubleValue() / ((Number) objA2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f13412b + "(" + this.f13413c + ")");
                        case 25:
                            if ((objA instanceof Number) && (objA2 instanceof Number)) {
                                if (!(objA instanceof Double) && !(objA2 instanceof Double)) {
                                    if (!(objA instanceof Float) && !(objA2 instanceof Float)) {
                                        if (!(objA instanceof Long) && !(objA2 instanceof Long)) {
                                            if (!(objA instanceof Integer) && !(objA2 instanceof Integer)) {
                                                if (!(objA instanceof Short) && !(objA2 instanceof Short)) {
                                                    aVar.a(Integer.valueOf(((Number) objA).byteValue() % ((Number) objA2).byteValue()));
                                                    return;
                                                } else {
                                                    aVar.a(Integer.valueOf(((Number) objA).shortValue() % ((Number) objA2).shortValue()));
                                                    return;
                                                }
                                            }
                                            aVar.a(Integer.valueOf(((Number) objA).intValue() % ((Number) objA2).intValue()));
                                            return;
                                        }
                                        aVar.a(Long.valueOf(((Number) objA).longValue() % ((Number) objA2).longValue()));
                                        return;
                                    }
                                    aVar.a(Float.valueOf(((Number) objA).floatValue() % ((Number) objA2).floatValue()));
                                    return;
                                }
                                aVar.a(Double.valueOf(((Number) objA).doubleValue() % ((Number) objA2).doubleValue()));
                                return;
                            }
                            throw new RuntimeException("Bad operator at line: " + this.f13412b + "(" + this.f13413c + ")");
                        default:
                            throw new RuntimeException("Bad operator at line: " + this.f13412b + "(" + this.f13413c + ")");
                    }
                case 5:
                    Object objA3 = aVar.a();
                    if (this.k == 26) {
                        aVar.a(Boolean.valueOf(!((Boolean) objA3).booleanValue()));
                        return;
                    }
                    throw new RuntimeException("Bad operator at line: " + this.f13412b + "(" + this.f13413c + ")");
                case 6:
                    ArrayList arrayList = new ArrayList();
                    if (this.s == 1) {
                        Object objA4 = aVar.a();
                        if (objA4 != null && objA4.getClass().isArray()) {
                            int length2 = Array.getLength(objA4);
                            for (int i4 = 0; i4 < length2; i4++) {
                                arrayList.add(Array.get(objA4, i4));
                            }
                        } else {
                            arrayList.add(objA4);
                        }
                    } else {
                        for (int i5 = 0; i5 < this.s; i5++) {
                            arrayList.add(aVar.a());
                        }
                    }
                    aVar.a(arrayList);
                    return;
                case 7:
                    HashMap map = new HashMap();
                    for (int i6 = 0; i6 < this.r; i6++) {
                        map.put(aVar.a(), aVar.a());
                    }
                    aVar.a(map);
                    return;
                case 8:
                    Object objA5 = aVar.a();
                    Object objA6 = aVar.a();
                    if (objA5 instanceof List) {
                        List list = (List) objA5;
                        if (objA6 instanceof aa) {
                            Number[] numberArrB = ((aa) objA6).b();
                            int iIntValue2 = numberArrB[0].intValue();
                            if (iIntValue2 < 0) {
                                iIntValue2 += list.size();
                            }
                            int iIntValue3 = numberArrB[1].intValue();
                            if (iIntValue3 < 0) {
                                iIntValue3 += list.size();
                            }
                            objSubstring = list.subList(iIntValue2, iIntValue3);
                        } else {
                            int iIntValue4 = ((Integer) objA6).intValue();
                            if (iIntValue4 < 0) {
                                iIntValue4 += list.size();
                            }
                            objSubstring = list.get(iIntValue4);
                        }
                    } else if (objA5 instanceof Map) {
                        objSubstring = ((Map) objA5).get(objA6);
                    } else if (objA5.getClass().isArray()) {
                        if (objA6 instanceof aa) {
                            int length3 = Array.getLength(objA5);
                            Number[] numberArrB2 = ((aa) objA6).b();
                            int iIntValue5 = numberArrB2[0].intValue();
                            if (iIntValue5 < 0) {
                                iIntValue5 += length3;
                            }
                            int iIntValue6 = numberArrB2[1].intValue();
                            if (iIntValue6 < 0) {
                                iIntValue6 += length3;
                            }
                            int i7 = iIntValue6 - iIntValue5;
                            Object objNewInstance = Array.newInstance(objA5.getClass().getComponentType(), i7);
                            System.arraycopy(objA5, iIntValue5, objNewInstance, 0, i7);
                            objSubstring = objNewInstance;
                        } else {
                            int iIntValue7 = ((Integer) objA6).intValue();
                            if (iIntValue7 < 0) {
                                iIntValue7 += Array.getLength(objA5);
                            }
                            objSubstring = Array.get(objA5, iIntValue7);
                        }
                    } else if (objA5 instanceof String) {
                        String str = (String) objA5;
                        if (objA6 instanceof aa) {
                            Number[] numberArrB3 = ((aa) objA6).b();
                            iIntValue = numberArrB3[0].intValue();
                            length = numberArrB3[1].intValue();
                        } else {
                            length = str.length();
                            iIntValue = ((Integer) objA6).intValue();
                        }
                        if (iIntValue < 0) {
                            iIntValue += str.length();
                        }
                        if (length < 0) {
                            length += str.length();
                        }
                        objSubstring = str.substring(iIntValue, length);
                    } else {
                        throw new IllegalArgumentException(objA5.getClass().getName() + " is not entry");
                    }
                    aVar.a(objSubstring);
                    return;
                case 9:
                    aVar.a(aVar.a(this.h));
                    return;
                case 10:
                    aVar.a(this.e, Class.forName(this.d));
                    return;
                case 11:
                    a(aVar.a(), aVar.f13415b);
                    return;
                case 12:
                    Object objA7 = aVar.a();
                    Object[] objArr = new Object[this.i];
                    for (int i8 = 0; i8 < this.i; i8++) {
                        objArr[i8] = aVar.a();
                    }
                    a(objA7, objArr, aVar.f13415b);
                    return;
                case 13:
                    a(aVar.a(this.n), aVar.f13415b);
                    return;
                case 14:
                    Class<?> clsA = aVar.a(this.n);
                    Object[] objArr2 = new Object[this.i];
                    for (int i9 = 0; i9 < this.i; i9++) {
                        objArr2[i9] = aVar.a();
                    }
                    a(clsA, objArr2, aVar.f13415b);
                    return;
                case 15:
                    Object objA8 = aVar.a();
                    y yVar = new y(11);
                    yVar.f13412b = this.f13412b;
                    yVar.f13413c = this.f13413c;
                    yVar.l = (String) aVar.a();
                    yVar.a(objA8, aVar.f13415b);
                    return;
                case 16:
                    Object objA9 = aVar.a();
                    y yVar2 = new y(12);
                    yVar2.f13412b = this.f13412b;
                    yVar2.f13413c = this.f13413c;
                    yVar2.p = (String) aVar.a();
                    yVar2.i = this.i;
                    Object[] objArr3 = new Object[this.i];
                    for (int i10 = 0; i10 < this.i; i10++) {
                        objArr3[i10] = aVar.a();
                    }
                    yVar2.a(objA9, objArr3, aVar.f13415b);
                    return;
                case 17:
                    Class<?> clsA2 = aVar.a(this.n);
                    y yVar3 = new y(13);
                    yVar3.f13412b = this.f13412b;
                    yVar3.f13413c = this.f13413c;
                    yVar3.l = (String) aVar.a();
                    yVar3.a(clsA2, aVar.f13415b);
                    return;
                case 18:
                    Class<?> clsA3 = aVar.a(this.n);
                    y yVar4 = new y(14);
                    yVar4.f13412b = this.f13412b;
                    yVar4.f13413c = this.f13413c;
                    yVar4.n = this.n;
                    yVar4.p = (String) aVar.a();
                    yVar4.i = this.i;
                    Object[] objArr4 = new Object[this.i];
                    for (int i11 = 0; i11 < this.i; i11++) {
                        objArr4[i11] = aVar.a();
                    }
                    yVar4.a(clsA3, objArr4, aVar.f13415b);
                    return;
                case 19:
                    aVar.a(this.h, aVar.a());
                    return;
                case 20:
                default:
                    return;
                case 21:
                    if (((Boolean) aVar.a()).booleanValue()) {
                        return;
                    }
                    aVar.f13414a = this.g;
                    return;
                case 22:
                    aVar.f13414a = this.g;
                    return;
                case 23:
                    Object objA10 = aVar.a();
                    Object objA11 = aVar.a();
                    Object objA12 = aVar.a();
                    if (objA10 instanceof List) {
                        List list2 = (List) objA10;
                        int iIntValue8 = ((Integer) objA11).intValue();
                        if (iIntValue8 < 0) {
                            iIntValue8 += list2.size();
                        }
                        list2.set(iIntValue8, objA12);
                        return;
                    }
                    if (objA10 instanceof Map) {
                        ((Map) objA10).put(objA11, objA12);
                        return;
                    }
                    if (objA10.getClass().isArray()) {
                        int iIntValue9 = ((Integer) objA11).intValue();
                        if (iIntValue9 < 0) {
                            iIntValue9 += Array.getLength(objA10);
                        }
                        Array.set(objA10, iIntValue9, objA12);
                        return;
                    }
                    throw new IllegalArgumentException(objA10.getClass().getName() + " is not entry");
                case 24:
                    b(aVar.a(), aVar.f13415b);
                    return;
                case 25:
                    Object objA13 = aVar.a();
                    y yVar5 = new y(24);
                    yVar5.f13412b = this.f13412b;
                    yVar5.f13413c = this.f13413c;
                    yVar5.l = (String) aVar.a();
                    yVar5.b(objA13, aVar.f13415b);
                    return;
                case 26:
                    b(aVar.a(this.n), aVar.f13415b);
                    return;
                case 27:
                    Class<?> clsA4 = aVar.a(this.n);
                    y yVar6 = new y(26);
                    yVar6.f13412b = this.f13412b;
                    yVar6.f13413c = this.f13413c;
                    yVar6.l = (String) aVar.a();
                    yVar6.b(clsA4, aVar.f13415b);
                    return;
                case 28:
                    List<Object> list3 = aVar.f13416c;
                    if (list3 != null) {
                        list3.add(aVar.a());
                    }
                    aVar.d = true;
                    aVar.e = true;
                    return;
                case 29:
                    int i12 = aVar.f13414a;
                    int i13 = this.j;
                    if (i13 > 0) {
                        aVar.f13414a = i13;
                    } else {
                        int i14 = i12 + 1;
                        int i15 = 1;
                        i13 = i12;
                        while (i15 > 0) {
                            int i16 = aVar.f.get(i14).f13411a;
                            if (i16 == 29) {
                                i15++;
                            } else if (i16 == 30) {
                                i15--;
                            }
                            if (i15 == 0) {
                                aVar.f13414a = i14;
                                i13 = i14;
                            }
                            i14++;
                        }
                    }
                    int i17 = i12 + 1;
                    if (i17 == i13) {
                        zVar = z.a(this.h, this.i, aVar.f, aVar.g, i17, i13, aVar.f13415b);
                    } else {
                        zVar = new z(this.h, this.i, aVar.f, aVar.g, i17, i13, aVar.f13415b);
                    }
                    String str2 = this.h;
                    if (str2 != null) {
                        aVar.b(str2, zVar);
                        return;
                    } else {
                        aVar.a(zVar);
                        return;
                    }
                case 30:
                    aVar.e = true;
                    return;
                case 31:
                    Object objB = aVar.b(this.h);
                    if (objB instanceof z) {
                        z zVar2 = (z) objB;
                        Object[] objArr5 = new Object[this.i];
                        for (int i18 = 0; i18 < this.i; i18++) {
                            objArr5[i18] = aVar.a();
                        }
                        LinkedList<Object> linkedListB = zVar2.b(objArr5);
                        if (linkedListB.size() > 0) {
                            aVar.a(linkedListB.get(0));
                            return;
                        }
                        return;
                    }
                    if (objB instanceof Method) {
                        aVar.f13415b.a((Method) objB, this.i);
                        return;
                    }
                    throw new NoSuchMethodException(this.h + " at line: " + this.f13412b + "(" + this.f13413c + ")");
                case 32:
                    Object objA14 = aVar.a();
                    if (objA14 instanceof z) {
                        z zVar3 = (z) objA14;
                        Object[] objArr6 = new Object[this.i];
                        for (int i19 = 0; i19 < this.i; i19++) {
                            objArr6[i19] = aVar.a();
                        }
                        LinkedList<Object> linkedListB2 = zVar3.b(objArr6);
                        if (linkedListB2.size() > 0) {
                            aVar.a(linkedListB2.get(0));
                            return;
                        }
                        return;
                    }
                    if (objA14 instanceof Method) {
                        aVar.f13415b.a((Method) objA14, this.i);
                        return;
                    }
                    throw new RuntimeException("at line: " + this.f13412b + "(" + this.f13413c + ")");
                case 33:
                    aVar.f13415b = aVar.f13415b.b();
                    return;
                case 34:
                    aVar.f13415b = aVar.f13415b.c();
                    return;
                case 35:
                    aVar.a(this.e, aVar.a(this.d));
                    return;
                case 36:
                    while (true) {
                        String[] strArr = this.o;
                        if (i3 >= strArr.length) {
                            return;
                        }
                        aVar.b(strArr[i3], aVar.a());
                        i3++;
                    }
                    break;
                case 37:
                    while (true) {
                        Object[] objArr7 = this.m;
                        if (i2 >= objArr7.length) {
                            return;
                        }
                        aVar.a(objArr7[i2]);
                        i2++;
                    }
                    break;
                case 38:
                    for (String str3 : this.o) {
                        aVar.a(aVar.b(str3));
                    }
                    return;
            }
        } catch (Throwable unused5) {
        }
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
    */
    void a(Object obj, Object[] objArr, s sVar) throws Throwable {
        byte[] bArr;
        String[] strArr;
        z zVar;
        String strValueOf;
        Object obj2;
        Class<?>[] parameterTypes;
        boolean[] zArr;
        boolean[] zArrA;
        Object obj3;
        Class<?>[] clsArr;
        Object[] objArrA = objArr;
        int i = 0;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object obj4 = map.get(this.p);
            if (obj4 != null) {
                if (obj4 instanceof z) {
                    LinkedList<Object> linkedListB = ((z) obj4).b(objArrA);
                    if (linkedListB.size() > 0) {
                        sVar.a(linkedListB.get(0));
                        return;
                    }
                    return;
                }
                if (obj4 instanceof Method) {
                    sVar.a((Method) obj4, objArrA);
                    return;
                }
            } else {
                if ((com.mob.commons.s.a("005j>djdkeiec").equals(this.p) || com.mob.commons.s.a("0115dg.eKfi)d(ef6f8gldjdkeiec").equals(this.p)) && objArrA.length == 1 && (obj3 = objArrA[0]) != null) {
                    if (obj3 instanceof Class) {
                        clsArr = new Class[]{(Class) obj3};
                    } else if (obj3 instanceof List) {
                        List list = (List) obj3;
                        clsArr = (Class[]) list.toArray(new Class[list.size()]);
                    } else {
                        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.f13412b + "(" + this.f13413c + ")");
                    }
                    sVar.a(sVar.a(obj, com.mob.commons.s.a("005j@djdkeiec").equals(this.p), clsArr));
                    return;
                }
                if ("iterator".equals(this.p) && objArrA.length == 0) {
                    sVar.a(map.entrySet().iterator());
                    return;
                } else if ("toJson".equals(this.p) && objArrA.length == 0) {
                    sVar.a(Class.forName("org.json.JSONObject").getDeclaredConstructor(Map.class).newInstance(obj));
                    return;
                }
            }
        } else if (obj instanceof z) {
            z zVar2 = (z) obj;
            if (com.mob.commons.s.a("004ifIfiDi").equals(this.p)) {
                sVar.a(zVar2.a(objArrA));
                return;
            } else if (com.mob.commons.s.a("008cMdgdjdjecdiEe-ej").equals(this.p)) {
                sVar.a(zVar2.a(sVar, this.f13412b, this.f13413c));
                return;
            }
        } else if (obj instanceof Method) {
            if (com.mob.commons.s.a("004if4fi(i").equals(this.p)) {
                z.a aVar = new z.a();
                s sVarB = sVar.b();
                try {
                    sVarB.a((Method) obj, objArrA);
                    aVar.f13421b = sVarB.a();
                } catch (Throwable th) {
                    aVar.f13420a = th;
                }
                sVar.a(aVar);
                return;
            }
            if (com.mob.commons.s.a("0133fi.fiQfdQccf fifidiff1gf").equals(this.p) && objArrA.length == 1) {
                ((Method) obj).setAccessible(((Boolean) objArrA[0]).booleanValue());
                return;
            }
        } else if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            int size = collection.size();
            if ("toArray".equals(this.p) && objArrA.length == 1 && (obj2 = objArrA[0]) != null && (obj2 instanceof Class)) {
                Object objNewInstance = Array.newInstance((Class<?>) obj2, size);
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Array.set(objNewInstance, i, it.next());
                    i++;
                }
                sVar.a(objNewInstance);
                return;
            }
        } else if (obj.getClass().isArray()) {
            if ("iterator".equals(this.p) && objArrA.length == 0) {
                ArrayList arrayList = new ArrayList();
                int length = Array.getLength(obj);
                while (i < length) {
                    arrayList.add(Array.get(obj, i));
                    i++;
                }
                sVar.a(arrayList.iterator());
                return;
            }
            if ("toList".equals(this.p) && objArrA.length == 0) {
                ArrayList arrayList2 = new ArrayList();
                int length2 = Array.getLength(obj);
                while (i < length2) {
                    arrayList2.add(Array.get(obj, i));
                    i++;
                }
                sVar.a(arrayList2);
                return;
            }
            if (obj.getClass().getComponentType() == Byte.TYPE) {
                if (com.mob.commons.s.a("003!dfdchi").equals(this.p) && objArrA.length == 0) {
                    byte[] bArr2 = (byte[]) obj;
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2, 0, bArr2.length);
                    Object objA = a(byteArrayInputStream);
                    byteArrayInputStream.close();
                    sVar.a(objA);
                    return;
                }
                if ("hex".equals(this.p) && objArrA.length == 0) {
                    sVar.a(a((byte[]) obj));
                    return;
                } else if ("sha".equals(this.p) && objArrA.length == 1) {
                    MessageDigest messageDigest = MessageDigest.getInstance((String) objArrA[0]);
                    messageDigest.update((byte[]) obj);
                    sVar.a(messageDigest.digest());
                    return;
                }
            }
        } else if (Iterator.class.isAssignableFrom(obj.getClass())) {
            if ("hasNext".equals(this.p)) {
                sVar.a(Boolean.valueOf(((Iterator) obj).hasNext()));
                return;
            } else if ("next".equals(this.p)) {
                sVar.a(((Iterator) obj).next());
                return;
            } else if ("remove".equals(this.p)) {
                ((Iterator) obj).remove();
                return;
            }
        } else if (obj instanceof aa.a) {
            if ("hasNext".equals(this.p) && objArrA.length == 0) {
                sVar.a(Boolean.valueOf(((aa.a) obj).a()));
                return;
            } else if ("next".equals(this.p) && objArrA.length == 0) {
                sVar.a(((aa.a) obj).b());
                return;
            }
        } else if (obj instanceof aa) {
            if ("iterator".equals(this.p) && objArrA.length == 0) {
                sVar.a(((aa) obj).a());
                return;
            }
            if ("isInRange".equals(this.p) && objArrA.length == 1) {
                sVar.a(Boolean.valueOf(((aa) obj).a((Number) objArrA[0])));
                return;
            }
            if ("contains".equals(this.p) && objArrA.length == 1) {
                sVar.a(Boolean.valueOf(((aa) obj).b((Number) objArrA[0])));
                return;
            } else if ("boundary".equals(this.p) && objArrA.length == 0) {
                sVar.a(((aa) obj).b());
                return;
            }
        } else if (obj instanceof String) {
            if ("getBytes".equals(this.p)) {
                if (objArrA.length == 0) {
                    sVar.a(((String) obj).getBytes());
                    return;
                } else if (objArrA.length == 1) {
                    Object obj5 = objArrA[0];
                    if (obj5 instanceof String) {
                        sVar.a(((String) obj).getBytes((String) obj5));
                        return;
                    }
                }
            } else if ("input".equals(this.p)) {
                if (objArrA.length == 0) {
                    sVar.a(new FileInputStream((String) obj));
                    return;
                } else if (objArrA.length == 1 && (objArrA[0] instanceof z)) {
                    FileInputStream fileInputStream = new FileInputStream((String) obj);
                    ((z) objArrA[0]).b(fileInputStream);
                    fileInputStream.close();
                    return;
                }
            } else if ("output".equals(this.p)) {
                if (objArrA.length == 0) {
                    sVar.a(new FileOutputStream((String) obj));
                    return;
                } else if (objArrA.length == 1 && (objArrA[0] instanceof z)) {
                    FileOutputStream fileOutputStream = new FileOutputStream((String) obj);
                    ((z) objArrA[0]).b(fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    return;
                }
            } else {
                File file = null;
                String strValueOf2 = null;
                String strValueOf3 = null;
                FileInputStream fileInputStream2 = null;
                arrayList = null;
                Collection arrayList3 = null;
                file = null;
                if (com.mob.commons.s.a("012?djYfd<dcgcdjdkdfgcdi<gf").equals(this.p)) {
                    if (objArrA.length == 0) {
                        strValueOf2 = "utf-8";
                    } else if (objArrA.length == 1) {
                        strValueOf2 = String.valueOf(objArrA[0]);
                    }
                    if (strValueOf2 != null) {
                        FileInputStream fileInputStream3 = new FileInputStream((String) obj);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr3 = new byte[4096];
                        for (int i2 = fileInputStream3.read(bArr3); i2 != -1; i2 = fileInputStream3.read(bArr3)) {
                            byteArrayOutputStream.write(bArr3, 0, i2);
                        }
                        fileInputStream3.close();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        sVar.a(new String(byteArrayOutputStream.toByteArray(), strValueOf2));
                        return;
                    }
                } else if (com.mob.commons.s.a("011QfgdjdiUif5fcdkgcdi]gf").equals(this.p)) {
                    if (objArrA.length == 1) {
                        strValueOf3 = String.valueOf(objArrA[0]);
                        strValueOf = "utf-8";
                    } else if (objArrA.length == 2) {
                        strValueOf3 = String.valueOf(objArrA[0]);
                        strValueOf = String.valueOf(objArrA[1]);
                    } else {
                        strValueOf = null;
                    }
                    if (strValueOf3 != null) {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(strValueOf3);
                        fileOutputStream2.write(((String) obj).getBytes(strValueOf));
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        return;
                    }
                } else if (com.mob.commons.s.a("009)djTfdTdcfedi%ef+fi").equals(this.p)) {
                    String str = "utf-8";
                    if (objArrA.length == 0) {
                        zVar = null;
                        fileInputStream2 = new FileInputStream((String) obj);
                    } else if (objArrA.length == 1) {
                        Object obj6 = objArrA[0];
                        if (obj6 instanceof String) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            str = (String) objArrA[0];
                            zVar = null;
                        } else if (obj6 instanceof z) {
                            fileInputStream2 = new FileInputStream((String) obj);
                            zVar = (z) objArrA[0];
                        } else {
                            zVar = null;
                        }
                    } else if (objArrA.length == 2 && (objArrA[0] instanceof String) && (objArrA[1] instanceof z)) {
                        fileInputStream2 = new FileInputStream((String) obj);
                        str = (String) objArrA[0];
                        zVar = (z) objArrA[1];
                    }
                    if (fileInputStream2 != null) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream2, str));
                        String line = bufferedReader.readLine();
                        if (zVar == null) {
                            ArrayList arrayList4 = new ArrayList();
                            while (line != null) {
                                arrayList4.add(line);
                                line = bufferedReader.readLine();
                            }
                            sVar.a(arrayList4);
                        } else {
                            while (line != null) {
                                zVar.b(line);
                                line = bufferedReader.readLine();
                            }
                        }
                        bufferedReader.close();
                        return;
                    }
                } else if (com.mob.commons.s.a("010CfgdjdiNifJfedi6ef]fi").equals(this.p)) {
                    String str2 = "utf-8";
                    if (objArrA.length >= 1) {
                        if (objArrA.length == 2) {
                            Object obj7 = objArrA[1];
                            if (obj7 instanceof String) {
                                str2 = (String) obj7;
                            }
                        }
                        Object obj8 = objArrA[0];
                        if (obj8 instanceof String) {
                            arrayList3 = new ArrayList();
                            arrayList3.add(objArrA[0]);
                        } else if (obj8 instanceof Collection) {
                            arrayList3 = (Collection) obj8;
                        } else if (obj8.getClass().isArray()) {
                            arrayList3 = new ArrayList();
                            int length3 = Array.getLength(objArrA[0]);
                            for (int i3 = 0; i3 < length3; i3++) {
                                arrayList3.add(Array.get(objArrA[0], i3));
                            }
                        }
                    }
                    if (arrayList3 != null) {
                        FileOutputStream fileOutputStream3 = new FileOutputStream((String) obj);
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            fileOutputStream3.write((it2.next() + HttpClient.NEWLINE).getBytes(str2));
                        }
                        fileOutputStream3.flush();
                        fileOutputStream3.close();
                        return;
                    }
                } else if (com.mob.commons.s.a("004fMei,fc").equals(this.p)) {
                    if (objArrA.length == 0) {
                        sVar.a(Runtime.getRuntime().exec((String) obj));
                        return;
                    }
                    if (objArrA.length == 1 || objArrA.length == 2) {
                        Object obj9 = objArrA[0];
                        if (obj9 instanceof String[]) {
                            strArr = (String[]) obj9;
                        } else if (obj9 instanceof List) {
                            List list2 = (List) obj9;
                            int size2 = list2.size();
                            String[] strArr2 = new String[size2];
                            for (int i4 = 0; i4 < size2; i4++) {
                                Object obj10 = list2.get(i4);
                                strArr2[i4] = obj10 == null ? null : String.valueOf(obj10);
                            }
                            strArr = strArr2;
                        } else {
                            strArr = null;
                        }
                        if (objArrA.length == 2) {
                            Object obj11 = objArrA[1];
                            if (obj11 instanceof File) {
                                file = (File) obj11;
                            }
                        }
                        if (strArr != null) {
                            sVar.a(Runtime.getRuntime().exec((String) obj, strArr, file));
                            return;
                        }
                    }
                } else if (com.mob.commons.s.a("007PefdjdkdffkVf$ei").equals(this.p) && objArrA.length == 0) {
                    String str3 = (String) obj;
                    int length4 = str3.length();
                    if (length4 % 2 == 1) {
                        length4++;
                        bArr = new byte[length4 / 2];
                        str3 = "0" + str3;
                    } else {
                        bArr = new byte[length4 / 2];
                    }
                    int i5 = 0;
                    while (i < length4) {
                        int i6 = i + 2;
                        bArr[i5] = (byte) Integer.parseInt(str3.substring(i, i6), 16);
                        i5++;
                        i = i6;
                    }
                    sVar.a(bArr);
                    return;
                }
            }
        } else if (obj instanceof InputStream) {
            if (com.mob.commons.s.a("017iTdkfl<didSeeWej(dgYiRelQiHdj6fd3df").equals(this.p) && objArrA.length == 0) {
                sVar.a(new DataInputStream((InputStream) obj));
                return;
            }
            if (com.mob.commons.s.a("021iVdkfjdgefef>fVdjJf%dceeVejXdg iCel!i8dj>fdKdf").equals(this.p) && objArrA.length == 0) {
                sVar.a(new BufferedInputStream((InputStream) obj));
                return;
            }
            if (com.mob.commons.s.a("017i?dkidijeeglee=ejWdgDi4el+i$dj@fdJdf").equals(this.p) && objArrA.length == 0) {
                sVar.a(new GZIPInputStream((InputStream) obj));
                return;
            } else if (com.mob.commons.s.a("019i9dkghffhgUfci:ee+ej'dgOiGel+i<dj4fdDdf").equals(this.p) && objArrA.length == 0) {
                sVar.a(new ObjectInputStream((InputStream) obj));
                return;
            } else if (com.mob.commons.s.a("003=dfdchi").equals(this.p) && objArrA.length == 0) {
                a((InputStream) obj);
            }
        } else if (obj instanceof OutputStream) {
            if (com.mob.commons.s.a("018iXdkflGdid-ghdg[ij_dg+iFel1i+dj(fd)df").equals(this.p) && objArrA.length == 0) {
                sVar.a(new DataOutputStream((OutputStream) obj));
                return;
            }
            if (com.mob.commons.s.a("022i6dkfjdgefefUf:dj fLdcghdgOij)dgTiIel(i+djBfd@df").equals(this.p) && objArrA.length == 0) {
                sVar.a(new BufferedOutputStream((OutputStream) obj));
                return;
            }
            if (com.mob.commons.s.a("018i)dkidijeeglghdg[ijMdgAiFel5iIdj:fd>df").equals(this.p) && objArrA.length == 0) {
                sVar.a(new GZIPOutputStream((OutputStream) obj));
                return;
            } else if (com.mob.commons.s.a("020iWdkghffhg?fci0ghdg>ijVdgLiMelDiVdj*fd_df").equals(this.p) && objArrA.length == 0) {
                sVar.a(new ObjectOutputStream((OutputStream) obj));
                return;
            }
        } else if (obj instanceof Class) {
            if (com.mob.commons.s.a("006NdidfCjGdkdjEi").equals(this.p)) {
                if (objArrA.length == 0) {
                    Class<?> cls = (Class) obj;
                    sVar.a(cls.getSimpleName(), cls);
                    return;
                } else if (objArrA.length == 1) {
                    Object obj12 = objArrA[0];
                    if (obj12 instanceof String) {
                        sVar.a((String) obj12, (Class<?>) obj);
                        return;
                    }
                }
            }
        } else if (obj instanceof Throwable) {
            if (com.mob.commons.s.a("005ih-djdkfg").equals(this.p) && objArrA.length == 0) {
                throw ((Throwable) obj);
            }
        } else if (AccessibleObject.class.isAssignableFrom(obj.getClass()) && com.mob.commons.s.a("013%fi>fi6fdQccf4fifidiff>gf").equals(this.p) && objArrA.length == 1) {
            ((AccessibleObject) obj).setAccessible(((Boolean) objArrA[0]).booleanValue());
            return;
        }
        if (com.mob.commons.s.a("004g6dk%c$eh").equals(this.p) && objArrA.length > 0 && (objArrA[0] instanceof z)) {
            synchronized (obj) {
                z zVar3 = (z) objArrA[0];
                int length5 = objArrA.length - 1;
                Object[] objArr2 = new Object[length5];
                if (objArrA.length > 1) {
                    System.arraycopy(objArrA, 1, objArr2, 0, length5);
                }
                LinkedList<Object> linkedListB2 = zVar3.b(objArr2);
                if (!linkedListB2.isEmpty()) {
                    sVar.a(linkedListB2.get(0));
                }
            }
            return;
        }
        Class<?> superclass = obj.getClass();
        if (sVar.g().a(obj, superclass, this.p, objArr, sVar)) {
            return;
        }
        for (Class<?> superclass2 = superclass; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
            boolean[][] zArr2 = new boolean[2][];
            Method methodA = sVar.g().a(superclass2, this.p, false, objArr, zArr2);
            if (methodA != null) {
                if (!zArr2[1][0]) {
                    objArrA = sVar.g().a(sVar, methodA.getParameterTypes(), objArrA, zArr2[0]);
                }
                methodA.setAccessible(true);
                if (methodA.getReturnType() == Void.TYPE) {
                    methodA.invoke(obj, objArrA);
                    return;
                } else {
                    sVar.a(methodA.invoke(obj, objArrA));
                    return;
                }
            }
        }
        while (superclass != null) {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method.getName().equals(this.p) && !Modifier.isStatic(method.getModifiers()) && (zArrA = sVar.g().a((parameterTypes = method.getParameterTypes()), objArrA, (zArr = new boolean[1]))) != null) {
                    if (!zArr[0]) {
                        objArrA = sVar.g().a(sVar, parameterTypes, objArrA, zArrA);
                    }
                    method.setAccessible(true);
                    if (method.getReturnType() == Void.TYPE) {
                        method.invoke(obj, objArrA);
                        return;
                    } else {
                        sVar.a(method.invoke(obj, objArrA));
                        return;
                    }
                }
            }
            superclass = superclass.getSuperclass();
        }
        throw new NoSuchMethodException("method name: " + this.p + " at line: " + this.f13412b + "(" + this.f13413c + ")");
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
