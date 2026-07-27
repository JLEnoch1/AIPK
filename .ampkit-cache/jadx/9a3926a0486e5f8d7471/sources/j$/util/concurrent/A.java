package j$.util.concurrent;

import g.AbstractC0350j$s0;
import g.C0277j$a0;
import g.C0310j$i0;
import g.j$B;
import java.io.ObjectStreamField;
import java.security.AccessController;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends Random {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicInteger f11258d = new AtomicInteger();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicLong f11259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal f11260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal f11261g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f11262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f11264c = true;

    static {
        long jI;
        if (((Boolean) AccessController.doPrivileged(new v())).booleanValue()) {
            byte[] seed = SecureRandom.getSeed(8);
            jI = ((long) seed[0]) & 255;
            for (int i6 = 1; i6 < 8; i6++) {
                jI = (jI << 8) | (((long) seed[i6]) & 255);
            }
        } else {
            jI = i(System.nanoTime()) ^ i(System.currentTimeMillis());
        }
        f11259e = new AtomicLong(jI);
        f11260f = new ThreadLocal();
        f11261g = new w();
        new ObjectStreamField("rnd", Long.TYPE);
        new ObjectStreamField("initialized", Boolean.TYPE);
    }

    A() {
    }

    static final int a(int i6) {
        int i7 = i6 ^ (i6 << 13);
        int i8 = i7 ^ (i7 >>> 17);
        int i9 = i8 ^ (i8 << 5);
        ((A) f11261g.get()).f11263b = i9;
        return i9;
    }

    public static A b() {
        A a6 = (A) f11261g.get();
        if (a6.f11263b == 0) {
            g();
        }
        return a6;
    }

    static final int c() {
        return ((A) f11261g.get()).f11263b;
    }

    static final void g() {
        int iAddAndGet = f11258d.addAndGet(-1640531527);
        if (iAddAndGet == 0) {
            iAddAndGet = 1;
        }
        long jI = i(f11259e.getAndAdd(-4942790177534073029L));
        A a6 = (A) f11261g.get();
        a6.f11262a = jI;
        a6.f11263b = iAddAndGet;
    }

    private static int h(long j6) {
        long j7 = (j6 ^ (j6 >>> 33)) * (-49064778989728563L);
        return (int) (((j7 ^ (j7 >>> 33)) * (-4265267296055464877L)) >>> 32);
    }

    private static long i(long j6) {
        long j7 = (j6 ^ (j6 >>> 33)) * (-49064778989728563L);
        long j8 = (j7 ^ (j7 >>> 33)) * (-4265267296055464877L);
        return j8 ^ (j8 >>> 33);
    }

    final double d(double d6, double d7) {
        double dNextLong = (nextLong() >>> 11) * 1.1102230246251565E-16d;
        if (d6 >= d7) {
            return dNextLong;
        }
        double d8 = ((d7 - d6) * dNextLong) + d6;
        return d8 >= d7 ? Double.longBitsToDouble(Double.doubleToLongBits(d7) - 1) : d8;
    }

    @Override // java.util.Random
    public final DoubleStream doubles() {
        return j$B.g(AbstractC0350j$s0.U(new x(0L, Long.MAX_VALUE, Double.MAX_VALUE, 0.0d)));
    }

    @Override // java.util.Random
    public final DoubleStream doubles(double d6, double d7) {
        if (d6 < d7) {
            return j$B.g(AbstractC0350j$s0.U(new x(0L, Long.MAX_VALUE, d6, d7)));
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    public final DoubleStream doubles(long j6) {
        if (j6 >= 0) {
            return j$B.g(AbstractC0350j$s0.U(new x(0L, j6, Double.MAX_VALUE, 0.0d)));
        }
        throw new IllegalArgumentException("size must be non-negative");
    }

    @Override // java.util.Random
    public final DoubleStream doubles(long j6, double d6, double d7) {
        if (j6 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (d6 < d7) {
            return j$B.g(AbstractC0350j$s0.U(new x(0L, j6, d6, d7)));
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    final int e(int i6, int i7) {
        int i8;
        int iH = h(j());
        if (i6 >= i7) {
            return iH;
        }
        int i9 = i7 - i6;
        int i10 = i9 - 1;
        if ((i9 & i10) == 0) {
            i8 = iH & i10;
        } else if (i9 > 0) {
            int iH2 = iH >>> 1;
            while (true) {
                int i11 = iH2 + i10;
                i8 = iH2 % i9;
                if (i11 - i8 >= 0) {
                    break;
                }
                iH2 = h(j()) >>> 1;
            }
        } else {
            while (true) {
                if (iH >= i6 && iH < i7) {
                    return iH;
                }
                iH = h(j());
            }
        }
        return i8 + i6;
    }

    final long f(long j6, long j7) {
        long jI = i(j());
        if (j6 >= j7) {
            return jI;
        }
        long j8 = j7 - j6;
        long j9 = j8 - 1;
        if ((j8 & j9) == 0) {
            return (jI & j9) + j6;
        }
        if (j8 > 0) {
            while (true) {
                long j10 = jI >>> 1;
                long j11 = j10 + j9;
                long j12 = j10 % j8;
                if (j11 - j12 >= 0) {
                    return j12 + j6;
                }
                jI = i(j());
            }
        } else {
            while (true) {
                if (jI >= j6 && jI < j7) {
                    return jI;
                }
                jI = i(j());
            }
        }
    }

    @Override // java.util.Random
    public final IntStream ints() {
        return C0277j$a0.g(AbstractC0350j$s0.e0(new y(0L, Long.MAX_VALUE, Integer.MAX_VALUE, 0)));
    }

    @Override // java.util.Random
    public final IntStream ints(int i6, int i7) {
        if (i6 < i7) {
            return C0277j$a0.g(AbstractC0350j$s0.e0(new y(0L, Long.MAX_VALUE, i6, i7)));
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    public final IntStream ints(long j6) {
        if (j6 >= 0) {
            return C0277j$a0.g(AbstractC0350j$s0.e0(new y(0L, j6, Integer.MAX_VALUE, 0)));
        }
        throw new IllegalArgumentException("size must be non-negative");
    }

    @Override // java.util.Random
    public final IntStream ints(long j6, int i6, int i7) {
        if (j6 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (i6 < i7) {
            return C0277j$a0.g(AbstractC0350j$s0.e0(new y(0L, j6, i6, i7)));
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    final long j() {
        long j6 = this.f11262a - 7046029254386353131L;
        this.f11262a = j6;
        return j6;
    }

    @Override // java.util.Random
    public final LongStream longs() {
        return C0310j$i0.g(AbstractC0350j$s0.g0(new z(0L, Long.MAX_VALUE, Long.MAX_VALUE, 0L)));
    }

    @Override // java.util.Random
    public final LongStream longs(long j6) {
        if (j6 >= 0) {
            return C0310j$i0.g(AbstractC0350j$s0.g0(new z(0L, j6, Long.MAX_VALUE, 0L)));
        }
        throw new IllegalArgumentException("size must be non-negative");
    }

    @Override // java.util.Random
    public final LongStream longs(long j6, long j7) {
        if (j6 < j7) {
            return C0310j$i0.g(AbstractC0350j$s0.g0(new z(0L, Long.MAX_VALUE, j6, j7)));
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    public final LongStream longs(long j6, long j7, long j8) {
        if (j6 < 0) {
            throw new IllegalArgumentException("size must be non-negative");
        }
        if (j7 < j8) {
            return C0310j$i0.g(AbstractC0350j$s0.g0(new z(0L, j6, j7, j8)));
        }
        throw new IllegalArgumentException("bound must be greater than origin");
    }

    @Override // java.util.Random
    protected final int next(int i6) {
        return (int) (i(j()) >>> (64 - i6));
    }

    @Override // java.util.Random
    public final boolean nextBoolean() {
        return h(j()) < 0;
    }

    @Override // java.util.Random
    public final double nextDouble() {
        return (i(j()) >>> 11) * 1.1102230246251565E-16d;
    }

    @Override // java.util.Random
    public final float nextFloat() {
        return (h(j()) >>> 8) * 5.9604645E-8f;
    }

    @Override // java.util.Random
    public final double nextGaussian() {
        ThreadLocal threadLocal = f11260f;
        Double d6 = (Double) threadLocal.get();
        if (d6 != null) {
            threadLocal.set(null);
            return d6.doubleValue();
        }
        while (true) {
            double dNextDouble = (nextDouble() * 2.0d) - 1.0d;
            double dNextDouble2 = (nextDouble() * 2.0d) - 1.0d;
            double d7 = (dNextDouble2 * dNextDouble2) + (dNextDouble * dNextDouble);
            if (d7 < 1.0d && d7 != 0.0d) {
                double dSqrt = StrictMath.sqrt((StrictMath.log(d7) * (-2.0d)) / d7);
                f11260f.set(new Double(dNextDouble2 * dSqrt));
                return dNextDouble * dSqrt;
            }
        }
    }

    @Override // java.util.Random
    public final int nextInt() {
        return h(j());
    }

    @Override // java.util.Random
    public final int nextInt(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("bound must be positive");
        }
        int iH = h(j());
        int i7 = i6 - 1;
        if ((i6 & i7) == 0) {
            return iH & i7;
        }
        while (true) {
            int i8 = iH >>> 1;
            int i9 = i8 + i7;
            int i10 = i8 % i6;
            if (i9 - i10 >= 0) {
                return i10;
            }
            iH = h(j());
        }
    }

    @Override // java.util.Random
    public final long nextLong() {
        return i(j());
    }

    @Override // java.util.Random
    public final void setSeed(long j6) {
        if (this.f11264c) {
            throw new UnsupportedOperationException();
        }
    }
}
