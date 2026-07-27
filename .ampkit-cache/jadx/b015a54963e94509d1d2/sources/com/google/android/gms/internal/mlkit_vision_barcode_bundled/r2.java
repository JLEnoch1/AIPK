package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f10847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f10848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f10849c;
    private static final q2 d;
    private static final boolean e;
    private static final boolean f;
    static final long g;
    static final boolean h;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    static {
        boolean z;
        boolean z2;
        q2 q2Var;
        Unsafe unsafeL = l();
        f10847a = unsafeL;
        int i = w.f10867a;
        f10848b = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zA = A(cls);
        f10849c = zA;
        boolean zA2 = A(Integer.TYPE);
        q2 o2Var = null;
        if (unsafeL != null) {
            if (zA) {
                o2Var = new p2(unsafeL);
            } else if (zA2) {
                o2Var = new o2(unsafeL);
            }
        }
        d = o2Var;
        if (o2Var == null) {
            z = false;
        } else {
            try {
                Class<?> cls2 = o2Var.f10844a.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                if (b() != null) {
                    z = true;
                }
            } catch (Throwable th) {
                m(th);
            }
        }
        e = z;
        q2 q2Var2 = d;
        if (q2Var2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls3 = q2Var2.f10844a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                Class<?> cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                m(th2);
                z2 = false;
            }
        }
        f = z2;
        g = E(byte[].class);
        E(boolean[].class);
        a(boolean[].class);
        E(int[].class);
        a(int[].class);
        E(long[].class);
        a(long[].class);
        E(float[].class);
        a(float[].class);
        E(double[].class);
        a(double[].class);
        E(Object[].class);
        a(Object[].class);
        Field fieldB = b();
        if (fieldB != null && (q2Var = d) != null) {
            q2Var.f10844a.objectFieldOffset(fieldB);
        }
        h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private r2() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean A(Class cls) {
        int i = w.f10867a;
        try {
            Class cls2 = f10848b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean B(Object obj, long j) {
        return d.g(obj, j);
    }

    static boolean C() {
        return f;
    }

    static boolean D() {
        return e;
    }

    private static int E(Class cls) {
        if (f) {
            return d.f10844a.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f) {
            return d.f10844a.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field b() {
        int i = w.f10867a;
        Field fieldC = c(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = c(Buffer.class, "address");
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j, byte b2) {
        q2 q2Var = d;
        long j2 = (-4) & j;
        int i = q2Var.f10844a.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        q2Var.f10844a.putInt(obj, j2, ((255 & b2) << i2) | (i & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j, byte b2) {
        q2 q2Var = d;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        q2Var.f10844a.putInt(obj, j2, ((255 & b2) << i) | (q2Var.f10844a.getInt(obj, j2) & (~(255 << i))));
    }

    static double f(Object obj, long j) {
        return d.a(obj, j);
    }

    static float g(Object obj, long j) {
        return d.b(obj, j);
    }

    static int h(Object obj, long j) {
        return d.f10844a.getInt(obj, j);
    }

    static long i(Object obj, long j) {
        return d.f10844a.getLong(obj, j);
    }

    static Object j(Class cls) {
        try {
            return f10847a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static Object k(Object obj, long j) {
        return d.f10844a.getObject(obj, j);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new n2());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(r2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j, boolean z) {
        d.c(obj, j, z);
    }

    static void s(byte[] bArr, long j, byte b2) {
        d.d(bArr, g + j, b2);
    }

    static void t(Object obj, long j, double d2) {
        d.e(obj, j, d2);
    }

    static void u(Object obj, long j, float f2) {
        d.f(obj, j, f2);
    }

    static void v(Object obj, long j, int i) {
        d.f10844a.putInt(obj, j, i);
    }

    static void w(Object obj, long j, long j2) {
        d.f10844a.putLong(obj, j, j2);
    }

    static void x(Object obj, long j, Object obj2) {
        d.f10844a.putObject(obj, j, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j) {
        return ((byte) ((d.f10844a.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j) {
        return ((byte) ((d.f10844a.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }
}
