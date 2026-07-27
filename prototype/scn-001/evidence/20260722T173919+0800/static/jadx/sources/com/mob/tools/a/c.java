package com.mob.tools.a;

import android.content.Context;
import android.os.Build;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.mob.commons.ab;
import com.mob.commons.m;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class c implements com.mob.tools.a.a {

    private static class b {

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f13761a;
        }

        /* JADX INFO: renamed from: com.mob.tools.a.c$b$b, reason: collision with other inner class name */
        public static final class C0515b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private transient ClassLoader f13762a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private transient Class<?> f13763b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private transient Object f13764c;
            private transient Object d;
            private transient Object[] e;
            private transient String f;
            private transient Class<?> g;
            private transient Object h;
            private transient long i;
            private transient long j;
            private transient long k;
            private transient int l;
            private transient int m;
            private transient int n;
            private transient int o;
            private transient int p;
            private volatile transient int q;
            private transient int r;
            private transient int s;
            private transient int t;
            private transient int u;
            private transient int v;
            private transient int w;
            private transient int x;
            private transient short y;
            private transient short z;
        }

        /* JADX INFO: renamed from: com.mob.tools.a.c$b$c, reason: collision with other inner class name */
        public static final class C0516c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private C0515b f13765a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private C0515b f13766b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private Object[] f13767c;
            private long d;
            private int e;
        }

        public static final class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f13768a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Member f13769b = null;
        }

        public static class e {
            /* JADX INFO: Access modifiers changed from: private */
            public static Object b(Object... objArr) {
                throw new IllegalStateException("i1");
            }

            private e(Object... objArr) {
                throw new IllegalStateException("i2");
            }
        }

        public static class f {
            private MethodType d;
            private f e;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final MethodType f13772c = null;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected final int f13770a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected final long f13771b = 0;
        }

        public static final class g extends f {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final C0515b f13773c = null;
        }

        public static class h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static int f13774a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static int f13775b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f13776c;
            private int d;
        }

        public static class i {
            /* JADX INFO: Access modifiers changed from: private */
            public static void c() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static void d() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b() {
        try {
            b.f fVar = new b.f();
            String str = ("" + fVar.f13772c + fVar.d + fVar.e + "00") + "" + new b.g().f13773c;
            b.d dVar = new b.d();
            String str2 = str + "" + dVar.f13769b + dVar.f13768a;
            b.C0515b c0515b = new b.C0515b();
            String str3 = (str2 + "" + c0515b.f13762a + c0515b.f13763b + c0515b.f13764c + c0515b.d + Arrays.toString(c0515b.e) + c0515b.f + c0515b.g + c0515b.h + c0515b.i + c0515b.j + c0515b.k + c0515b.l + c0515b.m + c0515b.n + c0515b.o + c0515b.p + c0515b.q + c0515b.r + c0515b.s + c0515b.t + c0515b.u + c0515b.v + c0515b.w + c0515b.x + ((int) c0515b.y) + ((int) c0515b.z)) + "" + new b.a().f13761a;
            b.C0516c c0516c = new b.C0516c();
            String str4 = str3 + "" + c0516c.f13765a + c0516c.f13766b + Arrays.toString(c0516c.f13767c) + c0516c.d + c0516c.e;
            b.h hVar = new b.h();
            String str5 = str4 + "" + hVar.f13776c + hVar.d + b.h.f13774a + b.h.f13775b;
            new b.i();
            b.i.c();
            b.i.d();
            b.e.b(new Object[0]);
            new b.e(new Object[]{str5});
        } catch (Throwable unused) {
        }
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static long f13758a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static long f13759b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static long f13760c = 0;
        private static long d = 0;
        private static long e = 0;
        private static long f = 0;
        private static long g = 0;
        private static long h = 0;
        private static long i = 0;
        private static long j = 0;
        private static long k = 0;
        private static long l = 0;
        private static boolean m = false;

        private static synchronized void a(int i2) {
            ab.a().a("usf", i2);
        }

        private static synchronized boolean b() {
            int iB = ab.a().b("usf", -1);
            if (iB == 1) {
                d.b("3xu ckFe f");
                return false;
            }
            if (iB != -1) {
                return true;
            }
            a(1);
            return true;
        }

        private static synchronized void c() {
            a(0);
        }

        private static boolean d() {
            try {
                int length = b.f.class.getDeclaredFields().length;
                String str = "f" + length;
                if (length != 5) {
                    d.b("3xu ckHpCz " + str);
                    return false;
                }
                int length2 = b.g.class.getDeclaredFields().length;
                String str2 = str + "|f" + length2;
                if (length2 != 1) {
                    d.b("3xu ckHpCz " + str2);
                    return false;
                }
                int length3 = b.d.class.getDeclaredFields().length;
                String str3 = str2 + "|f" + length3;
                if (length3 != 2) {
                    d.b("3xu ckHpCz " + str3);
                    return false;
                }
                int length4 = b.C0515b.class.getDeclaredFields().length;
                String str4 = str3 + "|f" + length4;
                if (length4 != 26) {
                    d.b("3xu ckHpCz " + str4);
                    return false;
                }
                int length5 = b.a.class.getDeclaredFields().length;
                String str5 = str4 + "|f" + length5;
                if (length5 != 1) {
                    d.b("3xu ckHpCz " + str5);
                    return false;
                }
                int length6 = b.C0516c.class.getDeclaredFields().length;
                String str6 = str5 + "|f" + length6;
                if (length6 != 5) {
                    d.b("3xu ckHpCz " + str6);
                    return false;
                }
                int length7 = b.h.class.getDeclaredFields().length;
                String str7 = str6 + "|f" + length7;
                if (length7 != 4) {
                    d.b("3xu ckHpCz " + str7);
                    return false;
                }
                int length8 = b.i.class.getDeclaredMethods().length;
                String str8 = str7 + "|m" + length8;
                if (length8 < 2) {
                    d.b("3xu ckHpCz " + str8);
                    return false;
                }
                int length9 = b.e.class.getDeclaredMethods().length;
                String str9 = str8 + "|m" + length9;
                if (length9 >= 1) {
                    return true;
                }
                d.b("3xu ckHpCz " + str9);
                return false;
            } catch (Throwable th) {
                d.a(th);
                return false;
            }
        }

        public static synchronized boolean a() throws Throwable {
            d.b("3xu ck");
            if (Build.VERSION.SDK_INT < 29) {
                return false;
            }
            if (C0517c.a()) {
                if (!b() || !d()) {
                    return false;
                }
                try {
                    Field[] declaredFields = b.C0516c.class.getDeclaredFields();
                    int length = declaredFields.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Field field = declaredFields[i2];
                        if (field.getType() == Long.TYPE) {
                            f13758a = C0517c.a(field);
                            break;
                        }
                        i2++;
                    }
                    if (a("", f13758a)) {
                        return false;
                    }
                    int length2 = declaredFields.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            break;
                        }
                        Field field2 = declaredFields[i3];
                        if (field2.getType() == b.C0515b.class) {
                            f13759b = C0517c.a(field2);
                            break;
                        }
                        i3++;
                    }
                    if (a("", f13759b)) {
                        return false;
                    }
                    Field[] declaredFields2 = b.f.class.getDeclaredFields();
                    int length3 = declaredFields2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length3) {
                            break;
                        }
                        Field field3 = declaredFields2[i4];
                        if (field3.getType() == Long.TYPE) {
                            f13760c = C0517c.a(field3);
                            break;
                        }
                        i4++;
                    }
                    if (a("", f13760c)) {
                        return false;
                    }
                    Field[] declaredFields3 = b.g.class.getDeclaredFields();
                    int length4 = declaredFields3.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length4) {
                            break;
                        }
                        Field field4 = declaredFields3[i5];
                        if (field4.getType() == b.C0515b.class) {
                            d = C0517c.a(field4);
                            break;
                        }
                        i5++;
                    }
                    if (a("", d)) {
                        return false;
                    }
                    Field[] declaredFields4 = b.C0515b.class.getDeclaredFields();
                    int length5 = declaredFields4.length;
                    int i6 = 0;
                    int i7 = 1;
                    while (true) {
                        if (i6 >= length5) {
                            break;
                        }
                        Field field5 = declaredFields4[i6];
                        if (field5.getType() == Long.TYPE) {
                            if (i7 == 1) {
                                f = C0517c.a(field5);
                            } else if (i7 == 2) {
                                e = C0517c.a(field5);
                            } else if (i7 == 3) {
                                g = C0517c.a(field5);
                                break;
                            }
                            i7++;
                        }
                        i6++;
                    }
                    if (a("", f)) {
                        return false;
                    }
                    if (a("", e)) {
                        return false;
                    }
                    if (a("", g)) {
                        return false;
                    }
                    Field[] declaredFields5 = b.d.class.getDeclaredFields();
                    int length6 = declaredFields5.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length6) {
                            break;
                        }
                        Field field6 = declaredFields5[i8];
                        if (field6.getType() == Member.class) {
                            h = C0517c.a(field6);
                            break;
                        }
                        i8++;
                    }
                    if (a("", h)) {
                        return false;
                    }
                    Method[] declaredMethods = b.i.class.getDeclaredMethods();
                    int length7 = declaredMethods.length;
                    long jA = 0;
                    long jA2 = 0;
                    int i9 = 0;
                    int i10 = 1;
                    while (true) {
                        if (i9 >= length7) {
                            break;
                        }
                        Method method = declaredMethods[i9];
                        if (method.getReturnType() == Void.TYPE) {
                            if (i10 == 1) {
                                method.setAccessible(true);
                                jA2 = C0517c.a(MethodHandles.lookup().unreflect(method), f13760c);
                                i10++;
                            } else if (i10 == 2) {
                                method.setAccessible(true);
                                jA = C0517c.a(MethodHandles.lookup().unreflect(method), f13760c);
                                break;
                            }
                        }
                        i9++;
                    }
                    long j2 = jA - jA2;
                    i = j2;
                    if (a("", j2)) {
                        return false;
                    }
                    long jA3 = (jA2 - C0517c.a(b.i.class, e)) - i;
                    j = jA3;
                    if (a("", jA3)) {
                        return false;
                    }
                    Field[] declaredFields6 = b.h.class.getDeclaredFields();
                    int length8 = declaredFields6.length;
                    MethodHandle methodHandleUnreflectGetter = null;
                    MethodHandle methodHandleUnreflectGetter2 = null;
                    int i11 = 0;
                    int i12 = 1;
                    while (true) {
                        if (i11 >= length8) {
                            break;
                        }
                        Field field7 = declaredFields6[i11];
                        if (field7.getType() == Integer.TYPE) {
                            if (i12 == 1) {
                                field7.setAccessible(true);
                                methodHandleUnreflectGetter2 = MethodHandles.lookup().unreflectGetter(field7);
                                i12++;
                            } else if (i12 == 2) {
                                field7.setAccessible(true);
                                methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(field7);
                                break;
                            }
                        }
                        i11++;
                    }
                    long jA4 = C0517c.a(methodHandleUnreflectGetter2, f13760c);
                    long jA5 = C0517c.a(methodHandleUnreflectGetter, f13760c) - jA4;
                    k = jA5;
                    if (a("", jA5)) {
                        return false;
                    }
                    long jA6 = jA4 - C0517c.a(b.h.class, f);
                    l = jA6;
                    if (a("", jA6)) {
                        return false;
                    }
                    c.b();
                } catch (Throwable unused) {
                }
                c();
            }
            m = true;
            return true;
        }

        public static synchronized <T> T a(String str, Object... objArr) throws Throwable {
            return (T) a(Class.forName(str), objArr);
        }

        public static synchronized <T> T a(Class<?> cls, Object... objArr) throws Throwable {
            Method method;
            T t;
            boolean zB = b();
            if (m && zB) {
                Method[] declaredMethods = b.e.class.getDeclaredMethods();
                int length = declaredMethods.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        method = null;
                        break;
                    }
                    method = declaredMethods[i2];
                    if (method.getReturnType() == Object.class) {
                        break;
                    }
                    i2++;
                }
                if (method != null) {
                    Constructor declaredConstructor = b.e.class.getDeclaredConstructor(Object[].class);
                    declaredConstructor.setAccessible(true);
                    long jA = C0517c.a(cls, e);
                    if (jA != 0) {
                        int iA = C0517c.a(jA);
                        for (int i3 = 0; i3 < iA; i3++) {
                            long j2 = i3;
                            long j3 = i;
                            Long.signum(j2);
                            long j4 = (j2 * j3) + jA + j;
                            C0517c.a(method, f13758a, j4);
                            if (m.a("006%gcbg c]bg'g[ge").equals(method.getName())) {
                                C0517c.a(declaredConstructor, f13758a, j4);
                                C0517c.a(declaredConstructor, f13759b, cls);
                                if (a(declaredConstructor.getParameterTypes(), objArr)) {
                                    try {
                                        t = (T) declaredConstructor.newInstance(objArr);
                                        c();
                                    } catch (Throwable unused) {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    c();
                    throw new NoSuchMethodException("n1");
                }
                throw new Throwable("x22");
            }
            throw new Throwable("x1 " + m + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + zB);
            return t;
        }

        public static synchronized <T> T a(String str, Object obj, String str2, Object... objArr) throws Throwable {
            return (T) a(Class.forName(str), obj, str2, objArr);
        }

        public static synchronized <T> T a(Class<?> cls, Object obj, String str, Object... objArr) throws Throwable {
            Method method;
            T t;
            boolean zB = b();
            if (m && zB) {
                Method[] declaredMethods = b.e.class.getDeclaredMethods();
                int length = declaredMethods.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        method = null;
                        break;
                    }
                    method = declaredMethods[i2];
                    if (method.getReturnType() == Object.class) {
                        break;
                    }
                    i2++;
                }
                if (method != null) {
                    method.setAccessible(true);
                    long jA = C0517c.a(cls, e);
                    if (jA != 0) {
                        int iA = C0517c.a(jA);
                        for (int i3 = 0; i3 < iA; i3++) {
                            long j2 = i3;
                            long j3 = i;
                            Long.signum(j2);
                            C0517c.a(method, f13758a, (j2 * j3) + jA + j);
                            if (str.equals(method.getName()) && a(method.getParameterTypes(), objArr)) {
                                try {
                                    t = (T) method.invoke(obj, objArr);
                                    c();
                                } catch (Throwable unused) {
                                    continue;
                                }
                            }
                        }
                    }
                    c();
                    throw new NoSuchMethodException("n2");
                }
                throw new Throwable("x22");
            }
            throw new Throwable("x2 " + m + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + zB);
            return t;
        }

        public static synchronized <T> T a(String str, String str2, Object obj) throws Throwable {
            return (T) a(Class.forName(str), str2, obj);
        }

        public static synchronized <T> T a(Class<?> cls, String str, Object obj) throws Throwable {
            MethodHandle methodHandleUnreflectGetter;
            T t;
            boolean zB = b();
            if (m && zB) {
                if (Build.VERSION.SDK_INT >= 26) {
                    for (Field field : b.h.class.getDeclaredFields()) {
                        if (field.getType() == Integer.TYPE && (obj != null || (field.getModifiers() & 8) != 0)) {
                            field.setAccessible(true);
                            methodHandleUnreflectGetter = MethodHandles.lookup().unreflectGetter(field);
                            break;
                        }
                    }
                    methodHandleUnreflectGetter = null;
                    if (methodHandleUnreflectGetter != null) {
                        long jA = C0517c.a(cls, obj == null ? g : f);
                        if (jA != 0) {
                            int iA = C0517c.a(jA);
                            for (int i2 = 0; i2 < iA; i2++) {
                                long j2 = i2;
                                long j3 = k;
                                Long.signum(j2);
                                C0517c.a(methodHandleUnreflectGetter, f13760c, (j2 * j3) + jA + l);
                                C0517c.a(methodHandleUnreflectGetter, d, (Object) null);
                                try {
                                    MethodHandles.Lookup lookup = MethodHandles.lookup();
                                    Method method = lookup.getClass().getMethod(m.a("012'bh:dKbbKdbe0djbgbhOdag"), MethodHandle.class);
                                    method.setAccessible(true);
                                    method.invoke(lookup, methodHandleUnreflectGetter);
                                } catch (Throwable unused) {
                                }
                                Field field2 = (Field) C0517c.b(C0517c.b(methodHandleUnreflectGetter, d), h);
                                if (field2.getName().equals(str)) {
                                    field2.setAccessible(true);
                                    try {
                                        t = (T) field2.get(obj);
                                        c();
                                    } catch (Throwable unused2) {
                                        continue;
                                    }
                                }
                            }
                        }
                        c();
                        throw new NoSuchMethodException("n3");
                    }
                    throw new Throwable("x34");
                }
                throw new Throwable("x33");
            }
            throw new Throwable("x3 " + m + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + zB);
            return t;
        }

        private static boolean a(String str, long j2) {
            if (j2 != 0) {
                return false;
            }
            try {
                String str2 = str + j2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR;
                d.b("3xu ckZr " + str2.substring(0, str2.length() - 1));
            } catch (Throwable unused) {
            }
            return true;
        }

        private static boolean a(Class<?>[] clsArr, Object[] objArr) {
            if ((clsArr != null && clsArr.length != 0) || (objArr != null && objArr.length != 0)) {
                if (clsArr.length != objArr.length) {
                    return false;
                }
                for (int i2 = 0; i2 < clsArr.length; i2++) {
                    if (clsArr[i2].isPrimitive()) {
                        Class<?> cls = clsArr[i2];
                        if (cls == Integer.TYPE && !(objArr[i2] instanceof Integer)) {
                            return false;
                        }
                        if (cls == Byte.TYPE && !(objArr[i2] instanceof Byte)) {
                            return false;
                        }
                        if (cls == Character.TYPE && !(objArr[i2] instanceof Character)) {
                            return false;
                        }
                        if (cls == Boolean.TYPE && !(objArr[i2] instanceof Boolean)) {
                            return false;
                        }
                        if (cls == Double.TYPE && !(objArr[i2] instanceof Double)) {
                            return false;
                        }
                        if (cls == Float.TYPE && !(objArr[i2] instanceof Float)) {
                            return false;
                        }
                        if (cls == Long.TYPE && !(objArr[i2] instanceof Long)) {
                            return false;
                        }
                        if (cls == Short.TYPE && !(objArr[i2] instanceof Short)) {
                            return false;
                        }
                    } else {
                        Object obj = objArr[i2];
                        if (obj != null && !clsArr[i2].isInstance(obj)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }

    public boolean a(Context context) {
        try {
            return a.a();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.mob.tools.a.c$c, reason: collision with other inner class name */
    private static class C0517c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Object f13777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f13778b;

        public static boolean a() throws Throwable {
            Object objInvoke = a(Class.forName(m.a("015]dgbeUcBbjbdbgdgRaMbjciQcEdg3b6cdNd")), m.a("009Cch0dg'ciAc!dgJb-cdBd"), new Class[0]).invoke(null, new Object[0]);
            f13777a = objInvoke;
            return objInvoke != null;
        }

        public static Object b(Object obj, long j) throws Throwable {
            return a(f13777a.getClass(), m.a("009_ch%dg'efddfe^dag"), Object.class, Long.TYPE).invoke(f13777a, obj, Long.valueOf(j));
        }

        public static long a(Object obj, long j) throws Throwable {
            return ((Long) a(f13777a.getClass(), m.a("007%ch[dgYdcbi,cOch"), Object.class, Long.TYPE).invoke(f13777a, obj, Long.valueOf(j))).longValue();
        }

        public static void a(Object obj, long j, long j2) throws Throwable {
            Class<?> cls = f13777a.getClass();
            String strA = m.a("007h4be3g3dcbiVc<ch");
            Class cls2 = Long.TYPE;
            a(cls, strA, Object.class, cls2, cls2).invoke(f13777a, obj, Long.valueOf(j), Long.valueOf(j2));
        }

        public static void a(Object obj, long j, Object obj2) throws Throwable {
            a(f13777a.getClass(), m.a("009hMbe8gLefddfe=dag"), Object.class, Long.TYPE, Object.class).invoke(f13777a, obj, Long.valueOf(j), obj2);
        }

        public static int a(long j) throws Throwable {
            return ((Integer) a(f13777a.getClass(), m.a("006-ch$dg]cc cg"), Long.TYPE).invoke(f13777a, Long.valueOf(j))).intValue();
        }

        public static long a(Field field) throws Throwable {
            return ((Long) a(f13777a.getClass(), m.a("017+biddfeXdagDeabgCde7baefcdcddgXdg"), Field.class).invoke(f13777a, field)).longValue();
        }

        private static Method a(Class cls, String str, Class... clsArr) throws Throwable {
            try {
                if (f13778b == null) {
                    f13778b = Class.class.getDeclaredMethod(m.a("017UchUdgWdjEdaeb@bh5d%bafa<dgfGbiba"), String.class, Class[].class);
                }
                Method method = (Method) f13778b.invoke(cls, str, clsArr);
                method.setAccessible(true);
                return method;
            } catch (Throwable unused) {
                Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            }
        }
    }

    @Override // com.mob.tools.a.a
    public <T> T a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.a((Class<?>) cls, obj, str, objArr);
    }

    @Override // com.mob.tools.a.a
    public <T> T a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.a(str, obj, str2, objArr);
    }

    @Override // com.mob.tools.a.a
    public <T> T a(String str) throws Throwable {
        return (T) a.a(str, new Object[0]);
    }

    @Override // com.mob.tools.a.a
    public <T> T a(String str, String str2, Object obj) throws Throwable {
        return (T) a.a(str, str2, obj);
    }

    @Override // com.mob.tools.a.a
    public <T> T a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        return (T) a.a(str, objArr);
    }
}
