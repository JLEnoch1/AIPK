package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f11716a = Logger.getLogger(f1.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Unsafe f11717b = F();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class<?> f11718c = com.google.protobuf.d.b();
    private static final boolean d = o(Long.TYPE);
    private static final boolean e = o(Integer.TYPE);
    private static final e f = D();
    private static final boolean g = V();
    private static final boolean h = U();
    static final long i;
    private static final long j;
    private static final long k;
    private static final long l;
    private static final long m;
    private static final long n;
    private static final long o;
    private static final long p;
    private static final long q;
    private static final long r;
    private static final long s;
    private static final long t;
    private static final long u;
    private static final long v;
    private static final int w;
    static final boolean x;

    static class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.f1.e
        public void c(long j, byte[] bArr, long j2, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.f1.e
        public boolean d(Object obj, long j) {
            return f1.x ? f1.s(obj, j) : f1.t(obj, j);
        }

        @Override // com.google.protobuf.f1.e
        public byte e(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.f1.e
        public byte f(Object obj, long j) {
            return f1.x ? f1.w(obj, j) : f1.x(obj, j);
        }

        @Override // com.google.protobuf.f1.e
        public double g(Object obj, long j) {
            return Double.longBitsToDouble(k(obj, j));
        }

        @Override // com.google.protobuf.f1.e
        public float h(Object obj, long j) {
            return Float.intBitsToFloat(i(obj, j));
        }

        @Override // com.google.protobuf.f1.e
        public long j(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.f1.e
        public void n(Object obj, long j, boolean z) {
            if (f1.x) {
                f1.K(obj, j, z);
            } else {
                f1.L(obj, j, z);
            }
        }

        @Override // com.google.protobuf.f1.e
        public void o(Object obj, long j, byte b2) {
            if (f1.x) {
                f1.N(obj, j, b2);
            } else {
                f1.O(obj, j, b2);
            }
        }

        @Override // com.google.protobuf.f1.e
        public void p(Object obj, long j, double d) {
            s(obj, j, Double.doubleToLongBits(d));
        }

        @Override // com.google.protobuf.f1.e
        public void q(Object obj, long j, float f) {
            r(obj, j, Float.floatToIntBits(f));
        }
    }

    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.f1.e
        public void c(long j, byte[] bArr, long j2, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.f1.e
        public boolean d(Object obj, long j) {
            return f1.x ? f1.s(obj, j) : f1.t(obj, j);
        }

        @Override // com.google.protobuf.f1.e
        public byte e(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.f1.e
        public byte f(Object obj, long j) {
            return f1.x ? f1.w(obj, j) : f1.x(obj, j);
        }

        @Override // com.google.protobuf.f1.e
        public double g(Object obj, long j) {
            return Double.longBitsToDouble(k(obj, j));
        }

        @Override // com.google.protobuf.f1.e
        public float h(Object obj, long j) {
            return Float.intBitsToFloat(i(obj, j));
        }

        @Override // com.google.protobuf.f1.e
        public long j(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.f1.e
        public void n(Object obj, long j, boolean z) {
            if (f1.x) {
                f1.K(obj, j, z);
            } else {
                f1.L(obj, j, z);
            }
        }

        @Override // com.google.protobuf.f1.e
        public void o(Object obj, long j, byte b2) {
            if (f1.x) {
                f1.N(obj, j, b2);
            } else {
                f1.O(obj, j, b2);
            }
        }

        @Override // com.google.protobuf.f1.e
        public void p(Object obj, long j, double d) {
            s(obj, j, Double.doubleToLongBits(d));
        }

        @Override // com.google.protobuf.f1.e
        public void q(Object obj, long j, float f) {
            r(obj, j, Float.floatToIntBits(f));
        }
    }

    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.f1.e
        public void c(long j, byte[] bArr, long j2, long j3) {
            this.f11719a.copyMemory((Object) null, j, bArr, f1.i + j2, j3);
        }

        @Override // com.google.protobuf.f1.e
        public boolean d(Object obj, long j) {
            return this.f11719a.getBoolean(obj, j);
        }

        @Override // com.google.protobuf.f1.e
        public byte e(long j) {
            return this.f11719a.getByte(j);
        }

        @Override // com.google.protobuf.f1.e
        public byte f(Object obj, long j) {
            return this.f11719a.getByte(obj, j);
        }

        @Override // com.google.protobuf.f1.e
        public double g(Object obj, long j) {
            return this.f11719a.getDouble(obj, j);
        }

        @Override // com.google.protobuf.f1.e
        public float h(Object obj, long j) {
            return this.f11719a.getFloat(obj, j);
        }

        @Override // com.google.protobuf.f1.e
        public long j(long j) {
            return this.f11719a.getLong(j);
        }

        @Override // com.google.protobuf.f1.e
        public void n(Object obj, long j, boolean z) {
            this.f11719a.putBoolean(obj, j, z);
        }

        @Override // com.google.protobuf.f1.e
        public void o(Object obj, long j, byte b2) {
            this.f11719a.putByte(obj, j, b2);
        }

        @Override // com.google.protobuf.f1.e
        public void p(Object obj, long j, double d) {
            this.f11719a.putDouble(obj, j, d);
        }

        @Override // com.google.protobuf.f1.e
        public void q(Object obj, long j, float f) {
            this.f11719a.putFloat(obj, j, f);
        }
    }

    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f11719a;

        e(Unsafe unsafe) {
            this.f11719a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f11719a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f11719a.arrayIndexScale(cls);
        }

        public abstract void c(long j, byte[] bArr, long j2, long j3);

        public abstract boolean d(Object obj, long j);

        public abstract byte e(long j);

        public abstract byte f(Object obj, long j);

        public abstract double g(Object obj, long j);

        public abstract float h(Object obj, long j);

        public final int i(Object obj, long j) {
            return this.f11719a.getInt(obj, j);
        }

        public abstract long j(long j);

        public final long k(Object obj, long j) {
            return this.f11719a.getLong(obj, j);
        }

        public final Object l(Object obj, long j) {
            return this.f11719a.getObject(obj, j);
        }

        public final long m(Field field) {
            return this.f11719a.objectFieldOffset(field);
        }

        public abstract void n(Object obj, long j, boolean z);

        public abstract void o(Object obj, long j, byte b2);

        public abstract void p(Object obj, long j, double d);

        public abstract void q(Object obj, long j, float f);

        public final void r(Object obj, long j, int i) {
            this.f11719a.putInt(obj, j, i);
        }

        public final void s(Object obj, long j, long j2) {
            this.f11719a.putLong(obj, j, j2);
        }

        public final void t(Object obj, long j, Object obj2) {
            this.f11719a.putObject(obj, j, obj2);
        }
    }

    static {
        long jK = k(byte[].class);
        i = jK;
        j = k(boolean[].class);
        k = l(boolean[].class);
        l = k(int[].class);
        m = l(int[].class);
        n = k(long[].class);
        o = l(long[].class);
        p = k(float[].class);
        q = l(float[].class);
        r = k(double[].class);
        s = l(double[].class);
        t = k(Object[].class);
        u = l(Object[].class);
        v = q(m());
        w = (int) (jK & 7);
        x = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private f1() {
    }

    static int A(Object obj, long j2) {
        return f.i(obj, j2);
    }

    static long B(long j2) {
        return f.j(j2);
    }

    static long C(Object obj, long j2) {
        return f.k(obj, j2);
    }

    private static e D() {
        Unsafe unsafe = f11717b;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.protobuf.d.c()) {
            return new d(unsafe);
        }
        if (d) {
            return new c(unsafe);
        }
        if (e) {
            return new b(unsafe);
        }
        return null;
    }

    static Object E(Object obj, long j2) {
        return f.l(obj, j2);
    }

    static Unsafe F() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean G() {
        return h;
    }

    static boolean H() {
        return g;
    }

    static long I(Field field) {
        return f.m(field);
    }

    static void J(Object obj, long j2, boolean z) {
        f.n(obj, j2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void K(Object obj, long j2, boolean z) {
        N(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void L(Object obj, long j2, boolean z) {
        O(obj, j2, z ? (byte) 1 : (byte) 0);
    }

    static void M(byte[] bArr, long j2, byte b2) {
        f.o(bArr, i + j2, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void N(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int iA = A(obj, j3);
        int i2 = ((~((int) j2)) & 3) << 3;
        R(obj, j3, ((255 & b2) << i2) | (iA & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void O(Object obj, long j2, byte b2) {
        long j3 = (-4) & j2;
        int i2 = (((int) j2) & 3) << 3;
        R(obj, j3, ((255 & b2) << i2) | (A(obj, j3) & (~(255 << i2))));
    }

    static void P(Object obj, long j2, double d2) {
        f.p(obj, j2, d2);
    }

    static void Q(Object obj, long j2, float f2) {
        f.q(obj, j2, f2);
    }

    static void R(Object obj, long j2, int i2) {
        f.r(obj, j2, i2);
    }

    static void S(Object obj, long j2, long j3) {
        f.s(obj, j2, j3);
    }

    static void T(Object obj, long j2, Object obj2) {
        f.t(obj, j2, obj2);
    }

    private static boolean U() {
        Unsafe unsafe = f11717b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            if (com.google.protobuf.d.c()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            f11716a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    private static boolean V() {
        Unsafe unsafe = f11717b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (m() == null) {
                return false;
            }
            if (com.google.protobuf.d.c()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th) {
            f11716a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    static long i(ByteBuffer byteBuffer) {
        return f.k(byteBuffer, v);
    }

    static <T> T j(Class<T> cls) {
        try {
            return (T) f11717b.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static int k(Class<?> cls) {
        if (h) {
            return f.a(cls);
        }
        return -1;
    }

    private static int l(Class<?> cls) {
        if (h) {
            return f.b(cls);
        }
        return -1;
    }

    private static Field m() {
        Field fieldP;
        if (com.google.protobuf.d.c() && (fieldP = p(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldP;
        }
        Field fieldP2 = p(Buffer.class, "address");
        if (fieldP2 == null || fieldP2.getType() != Long.TYPE) {
            return null;
        }
        return fieldP2;
    }

    static void n(long j2, byte[] bArr, long j3, long j4) {
        f.c(j2, bArr, j3, j4);
    }

    private static boolean o(Class<?> cls) {
        if (!com.google.protobuf.d.c()) {
            return false;
        }
        try {
            Class<?> cls2 = f11718c;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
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

    private static Field p(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long q(Field field) {
        e eVar;
        if (field == null || (eVar = f) == null) {
            return -1L;
        }
        return eVar.m(field);
    }

    static boolean r(Object obj, long j2) {
        return f.d(obj, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean s(Object obj, long j2) {
        return w(obj, j2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(Object obj, long j2) {
        return x(obj, j2) != 0;
    }

    static byte u(long j2) {
        return f.e(j2);
    }

    static byte v(byte[] bArr, long j2) {
        return f.f(bArr, i + j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte w(Object obj, long j2) {
        return (byte) ((A(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte x(Object obj, long j2) {
        return (byte) ((A(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3))) & 255);
    }

    static double y(Object obj, long j2) {
        return f.g(obj, j2);
    }

    static float z(Object obj, long j2) {
        return f.h(obj, j2);
    }
}
