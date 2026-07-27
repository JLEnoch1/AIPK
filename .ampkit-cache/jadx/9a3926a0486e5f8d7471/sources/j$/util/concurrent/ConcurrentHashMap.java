package j$.util.concurrent;

import a.j$a;
import j$.util.function.BiConsumer;
import j$.util.function.BiFunction;
import j$.util.function.Function;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public class ConcurrentHashMap extends AbstractMap implements java.util.concurrent.ConcurrentMap, Serializable, ConcurrentMap {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f11265g = (1 << (32 - 16)) - 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f11266h = 32 - 16;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f11267i = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Unsafe f11268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f11269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f11270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f11271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f11272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f11273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f11274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f11275q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile transient l[] f11276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile transient l[] f11277b;
    private volatile transient long baseCount;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile transient c[] f11278c;
    private volatile transient int cellsBusy;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient i f11279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient s f11280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient e f11281f;
    private volatile transient int sizeCtl;
    private volatile transient int transferIndex;

    static {
        new ObjectStreamField("segments", n[].class);
        Class cls = Integer.TYPE;
        new ObjectStreamField("segmentMask", cls);
        new ObjectStreamField("segmentShift", cls);
        try {
            Unsafe unsafeC = u.c();
            f11268j = unsafeC;
            f11269k = unsafeC.objectFieldOffset(ConcurrentHashMap.class.getDeclaredField("sizeCtl"));
            f11270l = unsafeC.objectFieldOffset(ConcurrentHashMap.class.getDeclaredField("transferIndex"));
            f11271m = unsafeC.objectFieldOffset(ConcurrentHashMap.class.getDeclaredField("baseCount"));
            f11272n = unsafeC.objectFieldOffset(ConcurrentHashMap.class.getDeclaredField("cellsBusy"));
            f11273o = unsafeC.objectFieldOffset(c.class.getDeclaredField("value"));
            f11274p = unsafeC.arrayBaseOffset(l[].class);
            int iArrayIndexScale = unsafeC.arrayIndexScale(l[].class);
            if (((iArrayIndexScale - 1) & iArrayIndexScale) != 0) {
                throw new Error("data type scale not a power of two");
            }
            f11275q = 31 - Integer.numberOfLeadingZeros(iArrayIndexScale);
        } catch (Exception e6) {
            throw new Error(e6);
        }
    }

    public ConcurrentHashMap() {
    }

    public ConcurrentHashMap(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException();
        }
        this.sizeCtl = i6 >= 536870912 ? 1073741824 : n(i6 + (i6 >>> 1) + 1);
    }

    public ConcurrentHashMap(int i6, float f6, int i7) {
        if (f6 <= 0.0f || i6 < 0 || i7 <= 0) {
            throw new IllegalArgumentException();
        }
        long j6 = (long) (((double) ((i6 < i7 ? i7 : i6) / f6)) + 1.0d);
        this.sizeCtl = j6 >= 1073741824 ? 1073741824 : n((int) j6);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a(long j6, int i6) {
        int length;
        c cVar;
        long jL;
        l[] lVarArr;
        int length2;
        l[] lVarArr2;
        c[] cVarArr = this.f11278c;
        if (cVarArr == null) {
            Unsafe unsafe = f11268j;
            long j7 = f11271m;
            long j8 = this.baseCount;
            jL = j8 + j6;
            if (!unsafe.compareAndSwapLong(this, j7, j8, jL)) {
                boolean z5 = true;
                if (cVarArr != null && (length = cVarArr.length - 1) >= 0 && (cVar = cVarArr[length & A.c()]) != null) {
                    Unsafe unsafe2 = f11268j;
                    long j9 = f11273o;
                    long j10 = cVar.value;
                    boolean zCompareAndSwapLong = unsafe2.compareAndSwapLong(cVar, j9, j10, j10 + j6);
                    if (!zCompareAndSwapLong) {
                        z5 = zCompareAndSwapLong;
                    } else if (i6 <= 1) {
                        return;
                    } else {
                        jL = l();
                    }
                }
                e(j6, z5);
                return;
            }
        }
        if (i6 < 0) {
            return;
        }
        while (true) {
            int i7 = this.sizeCtl;
            if (jL < i7 || (lVarArr = this.f11276a) == null || (length2 = lVarArr.length) >= 1073741824) {
                return;
            }
            int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(length2) | 32768;
            int i8 = f11266h;
            if (i7 < 0) {
                if ((i7 >>> i8) != iNumberOfLeadingZeros || i7 == iNumberOfLeadingZeros + 1 || i7 == iNumberOfLeadingZeros + f11265g || (lVarArr2 = this.f11277b) == null || this.transferIndex <= 0) {
                    return;
                }
                if (f11268j.compareAndSwapInt(this, f11269k, i7, i7 + 1)) {
                    o(lVarArr, lVarArr2);
                }
            } else if (f11268j.compareAndSwapInt(this, f11269k, i7, (iNumberOfLeadingZeros << i8) + 2)) {
                o(lVarArr, null);
            }
            jL = l();
        }
    }

    static final boolean b(l[] lVarArr, int i6, l lVar) {
        return j$a.b(f11268j, lVarArr, (((long) i6) << f11275q) + f11274p, lVar);
    }

    static Class c(Object obj) {
        Type[] actualTypeArguments;
        if (!(obj instanceof Comparable)) {
            return null;
        }
        Class<?> cls = obj.getClass();
        if (cls == String.class) {
            return cls;
        }
        Type[] genericInterfaces = cls.getGenericInterfaces();
        if (genericInterfaces == null) {
            return null;
        }
        for (Type type : genericInterfaces) {
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                if (parameterizedType.getRawType() == Comparable.class && (actualTypeArguments = parameterizedType.getActualTypeArguments()) != null && actualTypeArguments.length == 1 && actualTypeArguments[0] == cls) {
                    return cls;
                }
            }
        }
        return null;
    }

    static int d(Class cls, Object obj, Object obj2) {
        if (obj2 == null || obj2.getClass() != cls) {
            return 0;
        }
        return ((Comparable) obj).compareTo(obj2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x009d, code lost:
    
        if (r24.f11278c != r7) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009f, code lost:
    
        r1 = new j$.util.concurrent.c[r8 << 1];
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a4, code lost:
    
        if (r2 >= r8) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a6, code lost:
    
        r1[r2] = r7[r2];
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ad, code lost:
    
        r24.f11278c = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x001b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0102 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void e(long j6, boolean z5) {
        int iC;
        boolean z6;
        boolean z7;
        int length;
        boolean z8;
        int length2;
        int iC2 = A.c();
        if (iC2 == 0) {
            A.g();
            iC = A.c();
            z6 = true;
        } else {
            iC = iC2;
            z6 = z5;
        }
        int iA = iC;
        while (true) {
            boolean z9 = false;
            while (true) {
                c[] cVarArr = this.f11278c;
                if (cVarArr != null && (length = cVarArr.length) > 0) {
                    c cVar = cVarArr[(length - 1) & iA];
                    if (cVar != null) {
                        if (z6) {
                            Unsafe unsafe = f11268j;
                            long j7 = f11273o;
                            long j8 = cVar.value;
                            if (unsafe.compareAndSwapLong(cVar, j7, j8, j8 + j6)) {
                                return;
                            }
                            if (this.f11278c == cVarArr && length < f11267i) {
                                if (!z9) {
                                    z9 = true;
                                } else if (this.cellsBusy == 0 && unsafe.compareAndSwapInt(this, f11272n, 0, 1)) {
                                    try {
                                        break;
                                    } finally {
                                    }
                                }
                            }
                        } else {
                            z6 = true;
                        }
                        iA = A.a(iA);
                    } else if (this.cellsBusy == 0) {
                        c cVar2 = new c(j6);
                        if (this.cellsBusy == 0 && f11268j.compareAndSwapInt(this, f11272n, 0, 1)) {
                            try {
                                c[] cVarArr2 = this.f11278c;
                                if (cVarArr2 == null || (length2 = cVarArr2.length) <= 0) {
                                    z8 = false;
                                    if (!z8) {
                                        return;
                                    }
                                } else {
                                    int i6 = (length2 - 1) & iA;
                                    if (cVarArr2[i6] == null) {
                                        cVarArr2[i6] = cVar2;
                                        z8 = true;
                                    }
                                    if (!z8) {
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    z9 = false;
                    iA = A.a(iA);
                } else if (this.cellsBusy == 0 && this.f11278c == cVarArr && f11268j.compareAndSwapInt(this, f11272n, 0, 1)) {
                    try {
                        if (this.f11278c == cVarArr) {
                            c[] cVarArr3 = new c[2];
                            cVarArr3[iA & 1] = new c(j6);
                            this.f11278c = cVarArr3;
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            return;
                        }
                    } finally {
                    }
                } else {
                    Unsafe unsafe2 = f11268j;
                    long j9 = f11271m;
                    long j10 = this.baseCount;
                    if (unsafe2.compareAndSwapLong(this, j9, j10, j10 + j6)) {
                        return;
                    }
                }
            }
        }
    }

    private final l[] g() {
        while (true) {
            l[] lVarArr = this.f11276a;
            if (lVarArr != null && lVarArr.length != 0) {
                return lVarArr;
            }
            int i6 = this.sizeCtl;
            if (i6 < 0) {
                Thread.yield();
            } else if (f11268j.compareAndSwapInt(this, f11269k, i6, -1)) {
                try {
                    l[] lVarArr2 = this.f11276a;
                    if (lVarArr2 == null || lVarArr2.length == 0) {
                        int i7 = i6 > 0 ? i6 : 16;
                        l[] lVarArr3 = new l[i7];
                        this.f11276a = lVarArr3;
                        i6 = i7 - (i7 >>> 2);
                        lVarArr2 = lVarArr3;
                    }
                    this.sizeCtl = i6;
                    return lVarArr2;
                } catch (Throwable th) {
                    this.sizeCtl = i6;
                    throw th;
                }
            }
        }
    }

    static final void j(l[] lVarArr, int i6, l lVar) {
        f11268j.putObjectVolatile(lVarArr, (((long) i6) << f11275q) + f11274p, lVar);
    }

    static final int k(int i6) {
        return (i6 ^ (i6 >>> 16)) & Integer.MAX_VALUE;
    }

    static final l m(l[] lVarArr, int i6) {
        return (l) f11268j.getObjectVolatile(lVarArr, (((long) i6) << f11275q) + f11274p);
    }

    private static final int n(int i6) {
        int i7 = i6 - 1;
        int i8 = i7 | (i7 >>> 1);
        int i9 = i8 | (i8 >>> 2);
        int i10 = i9 | (i9 >>> 4);
        int i11 = i10 | (i10 >>> 8);
        int i12 = i11 | (i11 >>> 16);
        if (i12 < 0) {
            return 1;
        }
        if (i12 >= 1073741824) {
            return 1073741824;
        }
        return 1 + i12;
    }

    private final void o(l[] lVarArr, l[] lVarArr2) {
        l[] lVarArr3;
        ConcurrentHashMap concurrentHashMap;
        l[] lVarArr4;
        int i6;
        int i7;
        g gVar;
        ConcurrentHashMap concurrentHashMap2;
        int i8;
        l lVar;
        l lVar2;
        ConcurrentHashMap concurrentHashMap3 = this;
        int length = lVarArr.length;
        int i9 = f11267i;
        int i10 = i9 > 1 ? (length >>> 3) / i9 : length;
        int i11 = i10 < 16 ? 16 : i10;
        if (lVarArr2 == null) {
            try {
                l[] lVarArr5 = new l[length << 1];
                concurrentHashMap3.f11277b = lVarArr5;
                concurrentHashMap3.transferIndex = length;
                lVarArr3 = lVarArr5;
            } catch (Throwable unused) {
                concurrentHashMap3.sizeCtl = Integer.MAX_VALUE;
                return;
            }
        } else {
            lVarArr3 = lVarArr2;
        }
        int length2 = lVarArr3.length;
        g gVar2 = new g(lVarArr3);
        l[] lVarArr6 = lVarArr;
        ConcurrentHashMap concurrentHashMap4 = concurrentHashMap3;
        int i12 = 0;
        int i13 = 0;
        boolean zB = true;
        boolean z5 = false;
        while (true) {
            if (zB) {
                int i14 = i12 - 1;
                if (i14 >= i13 || z5) {
                    concurrentHashMap = concurrentHashMap4;
                    lVarArr4 = lVarArr6;
                    i12 = i14;
                    i13 = i13;
                    lVarArr6 = lVarArr4;
                    concurrentHashMap4 = concurrentHashMap;
                    zB = false;
                } else {
                    int i15 = concurrentHashMap4.transferIndex;
                    if (i15 <= 0) {
                        concurrentHashMap = concurrentHashMap4;
                        lVarArr4 = lVarArr6;
                        i12 = -1;
                    } else {
                        Unsafe unsafe = f11268j;
                        long j6 = f11270l;
                        int i16 = i15 > i11 ? i15 - i11 : 0;
                        concurrentHashMap = concurrentHashMap4;
                        lVarArr4 = lVarArr6;
                        int i17 = i13;
                        if (unsafe.compareAndSwapInt(this, j6, i15, i16)) {
                            i12 = i15 - 1;
                            i13 = i16;
                        } else {
                            lVarArr6 = lVarArr4;
                            i12 = i14;
                            i13 = i17;
                            concurrentHashMap4 = concurrentHashMap;
                        }
                    }
                    lVarArr6 = lVarArr4;
                    concurrentHashMap4 = concurrentHashMap;
                    zB = false;
                }
            } else {
                ConcurrentHashMap concurrentHashMap5 = concurrentHashMap4;
                l[] lVarArr7 = lVarArr6;
                int i18 = i13;
                r rVar = null;
                l lVar3 = null;
                if (i12 < 0 || i12 >= length || (i8 = i12 + length) >= length2) {
                    i6 = i11;
                    i7 = length2;
                    gVar = gVar2;
                    if (z5) {
                        this.f11277b = null;
                        this.f11276a = lVarArr3;
                        this.sizeCtl = (length << 1) - (length >>> 1);
                        return;
                    }
                    concurrentHashMap2 = this;
                    Unsafe unsafe2 = f11268j;
                    long j7 = f11269k;
                    int i19 = concurrentHashMap2.sizeCtl;
                    int i20 = i12;
                    if (!unsafe2.compareAndSwapInt(this, j7, i19, i19 - 1)) {
                        concurrentHashMap4 = concurrentHashMap2;
                        lVarArr6 = lVarArr7;
                        i12 = i20;
                    } else {
                        if (i19 - 2 != ((Integer.numberOfLeadingZeros(length) | 32768) << f11266h)) {
                            return;
                        }
                        i12 = length;
                        concurrentHashMap4 = concurrentHashMap2;
                        lVarArr6 = lVarArr7;
                        zB = true;
                        z5 = true;
                    }
                } else {
                    l lVarM = m(lVarArr7, i12);
                    if (lVarM == null) {
                        zB = b(lVarArr7, i12, gVar2);
                        i6 = i11;
                        i7 = length2;
                        gVar = gVar2;
                        lVarArr6 = lVarArr7;
                        concurrentHashMap4 = concurrentHashMap5;
                    } else {
                        int i21 = lVarM.f11294a;
                        if (i21 == -1) {
                            concurrentHashMap2 = concurrentHashMap3;
                            i6 = i11;
                            i7 = length2;
                            gVar = gVar2;
                            lVarArr6 = lVarArr7;
                            concurrentHashMap4 = concurrentHashMap5;
                            zB = true;
                        } else {
                            synchronized (lVarM) {
                                if (m(lVarArr7, i12) == lVarM) {
                                    if (i21 >= 0) {
                                        int i22 = i21 & length;
                                        l lVar4 = lVarM;
                                        for (l lVar5 = lVarM.f11297d; lVar5 != null; lVar5 = lVar5.f11297d) {
                                            int i23 = lVar5.f11294a & length;
                                            if (i23 != i22) {
                                                lVar4 = lVar5;
                                                i22 = i23;
                                            }
                                        }
                                        if (i22 == 0) {
                                            lVar = lVar4;
                                        } else {
                                            lVar = null;
                                            lVar3 = lVar4;
                                        }
                                        l lVar6 = lVarM;
                                        while (lVar6 != lVar4) {
                                            int i24 = lVar6.f11294a;
                                            int i25 = i11;
                                            Object obj = lVar6.f11295b;
                                            int i26 = length2;
                                            Object obj2 = lVar6.f11296c;
                                            if ((i24 & length) == 0) {
                                                lVar2 = lVar4;
                                                lVar = new l(i24, obj, obj2, lVar);
                                            } else {
                                                lVar2 = lVar4;
                                                lVar3 = new l(i24, obj, obj2, lVar3);
                                            }
                                            lVar6 = lVar6.f11297d;
                                            i11 = i25;
                                            length2 = i26;
                                            lVar4 = lVar2;
                                        }
                                        i6 = i11;
                                        i7 = length2;
                                        j(lVarArr3, i12, lVar);
                                        j(lVarArr3, i8, lVar3);
                                        j(lVarArr7, i12, gVar2);
                                        gVar = gVar2;
                                    } else {
                                        i6 = i11;
                                        i7 = length2;
                                        if (lVarM instanceof q) {
                                            q qVar = (q) lVarM;
                                            r rVar2 = null;
                                            r rVar3 = null;
                                            l lVar7 = qVar.f11313f;
                                            int i27 = 0;
                                            int i28 = 0;
                                            r rVar4 = null;
                                            while (lVar7 != null) {
                                                q qVar2 = qVar;
                                                int i29 = lVar7.f11294a;
                                                g gVar3 = gVar2;
                                                r rVar5 = new r(i29, lVar7.f11295b, lVar7.f11296c, null, null);
                                                if ((i29 & length) == 0) {
                                                    rVar5.f11318h = rVar3;
                                                    if (rVar3 == null) {
                                                        rVar = rVar5;
                                                    } else {
                                                        rVar3.f11297d = rVar5;
                                                    }
                                                    i27++;
                                                    rVar3 = rVar5;
                                                } else {
                                                    rVar5.f11318h = rVar2;
                                                    if (rVar2 == null) {
                                                        rVar4 = rVar5;
                                                    } else {
                                                        rVar2.f11297d = rVar5;
                                                    }
                                                    i28++;
                                                    rVar2 = rVar5;
                                                }
                                                lVar7 = lVar7.f11297d;
                                                qVar = qVar2;
                                                gVar2 = gVar3;
                                            }
                                            q qVar3 = qVar;
                                            g gVar4 = gVar2;
                                            l lVarR = i27 <= 6 ? r(rVar) : i28 != 0 ? new q(rVar) : qVar3;
                                            l lVarR2 = i28 <= 6 ? r(rVar4) : i27 != 0 ? new q(rVar4) : qVar3;
                                            j(lVarArr3, i12, lVarR);
                                            j(lVarArr3, i8, lVarR2);
                                            gVar = gVar4;
                                            j(lVarArr, i12, gVar);
                                            lVarArr7 = lVarArr;
                                        }
                                    }
                                    zB = true;
                                } else {
                                    i6 = i11;
                                    i7 = length2;
                                }
                                gVar = gVar2;
                            }
                            concurrentHashMap4 = this;
                            lVarArr6 = lVarArr7;
                        }
                    }
                    concurrentHashMap2 = this;
                }
                gVar2 = gVar;
                concurrentHashMap3 = concurrentHashMap2;
                i13 = i18;
                i11 = i6;
                length2 = i7;
            }
        }
    }

    private final void p(l[] lVarArr, int i6) {
        int length = lVarArr.length;
        if (length < 64) {
            q(length << 1);
            return;
        }
        l lVarM = m(lVarArr, i6);
        if (lVarM == null || lVarM.f11294a < 0) {
            return;
        }
        synchronized (lVarM) {
            if (m(lVarArr, i6) == lVarM) {
                r rVar = null;
                l lVar = lVarM;
                r rVar2 = null;
                while (lVar != null) {
                    r rVar3 = new r(lVar.f11294a, lVar.f11295b, lVar.f11296c, null, null);
                    rVar3.f11318h = rVar2;
                    if (rVar2 == null) {
                        rVar = rVar3;
                    } else {
                        rVar2.f11297d = rVar3;
                    }
                    lVar = lVar.f11297d;
                    rVar2 = rVar3;
                }
                j(lVarArr, i6, new q(rVar));
            }
        }
    }

    private final void q(int i6) {
        int length;
        l[] lVarArr;
        int iN = i6 >= 536870912 ? 1073741824 : n(i6 + (i6 >>> 1) + 1);
        while (true) {
            int i7 = this.sizeCtl;
            if (i7 < 0) {
                return;
            }
            l[] lVarArr2 = this.f11276a;
            if (lVarArr2 == null || (length = lVarArr2.length) == 0) {
                int i8 = i7 > iN ? i7 : iN;
                if (f11268j.compareAndSwapInt(this, f11269k, i7, -1)) {
                    try {
                        if (this.f11276a == lVarArr2) {
                            this.f11276a = new l[i8];
                            i7 = i8 - (i8 >>> 2);
                        }
                    } finally {
                        this.sizeCtl = i7;
                    }
                } else {
                    continue;
                }
            } else {
                if (iN <= i7 || length >= 1073741824) {
                    return;
                }
                if (lVarArr2 == this.f11276a) {
                    int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(length) | 32768;
                    int i9 = f11266h;
                    if (i7 < 0) {
                        if ((i7 >>> i9) != iNumberOfLeadingZeros || i7 == iNumberOfLeadingZeros + 1 || i7 == iNumberOfLeadingZeros + f11265g || (lVarArr = this.f11277b) == null || this.transferIndex <= 0) {
                            return;
                        }
                        if (f11268j.compareAndSwapInt(this, f11269k, i7, i7 + 1)) {
                            o(lVarArr2, lVarArr);
                        }
                    } else if (f11268j.compareAndSwapInt(this, f11269k, i7, (iNumberOfLeadingZeros << i9) + 2)) {
                        o(lVarArr2, null);
                    }
                } else {
                    continue;
                }
            }
        }
    }

    static l r(r rVar) {
        l lVar = null;
        l lVar2 = null;
        for (l lVar3 = rVar; lVar3 != null; lVar3 = lVar3.f11297d) {
            l lVar4 = new l(lVar3.f11294a, lVar3.f11295b, lVar3.f11296c, null);
            if (lVar2 == null) {
                lVar = lVar4;
            } else {
                lVar2.f11297d = lVar4;
            }
            lVar2 = lVar4;
        }
        return lVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        l lVarM;
        l[] lVarArrF = this.f11276a;
        long j6 = 0;
        loop0: while (true) {
            int i6 = 0;
            while (lVarArrF != null && i6 < lVarArrF.length) {
                lVarM = m(lVarArrF, i6);
                if (lVarM == null) {
                    i6++;
                } else {
                    int i7 = lVarM.f11294a;
                    if (i7 == -1) {
                        break;
                    }
                    synchronized (lVarM) {
                        if (m(lVarArrF, i6) == lVarM) {
                            for (l lVar = i7 >= 0 ? lVarM : lVarM instanceof q ? ((q) lVarM).f11313f : null; lVar != null; lVar = lVar.f11297d) {
                                j6--;
                            }
                            j(lVarArrF, i6, null);
                            i6++;
                        }
                    }
                }
            }
            lVarArrF = f(lVarArrF, lVarM);
        }
        if (j6 != 0) {
            a(j6, -1);
        }
    }

    @Override // j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        int i6;
        l lVar;
        Object objP;
        Object obj2;
        if (obj == null || biFunction == null) {
            throw null;
        }
        int iK = k(obj.hashCode());
        l[] lVarArrG = this.f11276a;
        int i7 = 0;
        Object obj3 = null;
        int i8 = 0;
        while (true) {
            if (lVarArrG != null) {
                int length = lVarArrG.length;
                if (length != 0) {
                    int i9 = (length - 1) & iK;
                    l lVarM = m(lVarArrG, i9);
                    if (lVarM == null) {
                        m mVar = new m();
                        synchronized (mVar) {
                            if (b(lVarArrG, i9, mVar)) {
                                try {
                                    Object objP2 = biFunction.p(obj, null);
                                    if (objP2 != null) {
                                        lVar = new l(iK, obj, objP2, null);
                                        i6 = 1;
                                    } else {
                                        i6 = i7;
                                        lVar = null;
                                    }
                                    j(lVarArrG, i9, lVar);
                                    i7 = i6;
                                    obj3 = objP2;
                                    i8 = 1;
                                } catch (Throwable th) {
                                    j(lVarArrG, i9, null);
                                    throw th;
                                }
                            }
                        }
                        if (i8 != 0) {
                        }
                    } else {
                        int i10 = lVarM.f11294a;
                        if (i10 == -1) {
                            lVarArrG = f(lVarArrG, lVarM);
                        } else {
                            synchronized (lVarM) {
                                try {
                                    if (m(lVarArrG, i9) == lVarM) {
                                        if (i10 >= 0) {
                                            l lVar2 = null;
                                            l lVar3 = lVarM;
                                            int i11 = 1;
                                            while (true) {
                                                if (lVar3.f11294a == iK && ((obj2 = lVar3.f11295b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                    break;
                                                }
                                                l lVar4 = lVar3.f11297d;
                                                if (lVar4 == null) {
                                                    Object objP3 = biFunction.p(obj, null);
                                                    if (objP3 != null) {
                                                        lVar3.f11297d = new l(iK, obj, objP3, null);
                                                        objP = objP3;
                                                        i7 = 1;
                                                    } else {
                                                        objP = objP3;
                                                    }
                                                } else {
                                                    i11++;
                                                    lVar2 = lVar3;
                                                    lVar3 = lVar4;
                                                }
                                            }
                                            objP = biFunction.p(obj, lVar3.f11296c);
                                            if (objP != null) {
                                                lVar3.f11296c = objP;
                                            } else {
                                                l lVar5 = lVar3.f11297d;
                                                if (lVar2 != null) {
                                                    lVar2.f11297d = lVar5;
                                                } else {
                                                    j(lVarArrG, i9, lVar5);
                                                }
                                                i7 = -1;
                                            }
                                            i8 = i11;
                                            obj3 = objP;
                                        } else if (lVarM instanceof q) {
                                            q qVar = (q) lVarM;
                                            r rVar = qVar.f11312e;
                                            r rVarB = rVar != null ? rVar.b(iK, obj, null) : null;
                                            Object objP4 = biFunction.p(obj, rVarB == null ? null : rVarB.f11296c);
                                            if (objP4 == null) {
                                                if (rVarB != null) {
                                                    if (qVar.g(rVarB)) {
                                                        j(lVarArrG, i9, r(qVar.f11313f));
                                                    }
                                                    obj3 = objP4;
                                                    i7 = -1;
                                                } else {
                                                    obj3 = objP4;
                                                }
                                                i8 = 1;
                                            } else if (rVarB != null) {
                                                rVarB.f11296c = objP4;
                                                obj3 = objP4;
                                                i8 = 1;
                                            } else {
                                                qVar.f(iK, obj, objP4);
                                                obj3 = objP4;
                                                i7 = 1;
                                                i8 = 1;
                                            }
                                        }
                                    }
                                } finally {
                                }
                            }
                            if (i8 != 0) {
                                if (i8 >= 8) {
                                    p(lVarArrG, i9);
                                }
                            }
                        }
                    }
                }
            }
            lVarArrG = g();
        }
        if (i7 != 0) {
            a(i7, i8);
        }
        return obj3;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object compute(Object obj, java.util.function.BiFunction biFunction) {
        return compute(obj, BiFunction.VivifiedWrapper.convert(biFunction));
    }

    @Override // j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        r rVarB;
        Object objA;
        Object obj2;
        Object obj3;
        if (obj == null || function == null) {
            throw null;
        }
        int iK = k(obj.hashCode());
        l[] lVarArrG = this.f11276a;
        Object objA2 = null;
        int i6 = 0;
        while (true) {
            if (lVarArrG != null) {
                int length = lVarArrG.length;
                if (length != 0) {
                    int i7 = (length - 1) & iK;
                    l lVarM = m(lVarArrG, i7);
                    boolean z5 = true;
                    if (lVarM == null) {
                        m mVar = new m();
                        synchronized (mVar) {
                            if (b(lVarArrG, i7, mVar)) {
                                try {
                                    Object objA3 = function.a(obj);
                                    j(lVarArrG, i7, objA3 != null ? new l(iK, obj, objA3, null) : null);
                                    objA2 = objA3;
                                    i6 = 1;
                                } catch (Throwable th) {
                                    j(lVarArrG, i7, null);
                                    throw th;
                                }
                            }
                        }
                        if (i6 != 0) {
                            break;
                        }
                    } else {
                        int i8 = lVarM.f11294a;
                        if (i8 == -1) {
                            lVarArrG = f(lVarArrG, lVarM);
                        } else {
                            synchronized (lVarM) {
                                if (m(lVarArrG, i7) == lVarM) {
                                    if (i8 >= 0) {
                                        l lVar = lVarM;
                                        int i9 = 1;
                                        while (true) {
                                            if (lVar.f11294a == iK && ((obj3 = lVar.f11295b) == obj || (obj3 != null && obj.equals(obj3)))) {
                                                break;
                                            }
                                            l lVar2 = lVar.f11297d;
                                            if (lVar2 == null) {
                                                objA = function.a(obj);
                                                if (objA != null) {
                                                    lVar.f11297d = new l(iK, obj, objA, null);
                                                } else {
                                                    obj2 = objA;
                                                }
                                            } else {
                                                i9++;
                                                lVar = lVar2;
                                            }
                                        }
                                        obj2 = lVar.f11296c;
                                        objA = obj2;
                                        z5 = false;
                                        i6 = i9;
                                        objA2 = objA;
                                    } else if (lVarM instanceof q) {
                                        q qVar = (q) lVarM;
                                        r rVar = qVar.f11312e;
                                        if (rVar == null || (rVarB = rVar.b(iK, obj, null)) == null) {
                                            objA2 = function.a(obj);
                                            if (objA2 != null) {
                                                qVar.f(iK, obj, objA2);
                                                i6 = 2;
                                            }
                                        } else {
                                            objA2 = rVarB.f11296c;
                                        }
                                        i6 = 2;
                                    }
                                }
                                z5 = false;
                            }
                            if (i6 != 0) {
                                if (i6 >= 8) {
                                    p(lVarArrG, i7);
                                }
                                if (!z5) {
                                    return objA2;
                                }
                            }
                        }
                    }
                }
            }
            lVarArrG = g();
        }
        if (objA2 != null) {
            a(1L, i6);
        }
        return objA2;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object computeIfAbsent(Object obj, java.util.function.Function function) {
        return computeIfAbsent(obj, Function.VivifiedWrapper.convert(function));
    }

    @Override // j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        r rVarB;
        Object obj2;
        if (obj == null || biFunction == null) {
            throw null;
        }
        int iK = k(obj.hashCode());
        l[] lVarArrG = this.f11276a;
        int i6 = 0;
        Object objP = null;
        int i7 = 0;
        while (true) {
            if (lVarArrG != null) {
                int length = lVarArrG.length;
                if (length != 0) {
                    int i8 = (length - 1) & iK;
                    l lVarM = m(lVarArrG, i8);
                    if (lVarM == null) {
                        break;
                    }
                    int i9 = lVarM.f11294a;
                    if (i9 == -1) {
                        lVarArrG = f(lVarArrG, lVarM);
                    } else {
                        synchronized (lVarM) {
                            try {
                                if (m(lVarArrG, i8) == lVarM) {
                                    if (i9 >= 0) {
                                        i7 = 1;
                                        l lVar = null;
                                        l lVar2 = lVarM;
                                        while (true) {
                                            if (lVar2.f11294a == iK && ((obj2 = lVar2.f11295b) == obj || (obj2 != null && obj.equals(obj2)))) {
                                                break;
                                            }
                                            l lVar3 = lVar2.f11297d;
                                            if (lVar3 == null) {
                                                break;
                                            }
                                            i7++;
                                            lVar = lVar2;
                                            lVar2 = lVar3;
                                        }
                                        objP = biFunction.p(obj, lVar2.f11296c);
                                        if (objP != null) {
                                            lVar2.f11296c = objP;
                                        } else {
                                            l lVar4 = lVar2.f11297d;
                                            if (lVar != null) {
                                                lVar.f11297d = lVar4;
                                            } else {
                                                j(lVarArrG, i8, lVar4);
                                            }
                                            i6 = -1;
                                        }
                                    } else if (lVarM instanceof q) {
                                        q qVar = (q) lVarM;
                                        r rVar = qVar.f11312e;
                                        if (rVar != null && (rVarB = rVar.b(iK, obj, null)) != null) {
                                            objP = biFunction.p(obj, rVarB.f11296c);
                                            if (objP != null) {
                                                rVarB.f11296c = objP;
                                            } else {
                                                if (qVar.g(rVarB)) {
                                                    j(lVarArrG, i8, r(qVar.f11313f));
                                                }
                                                i6 = -1;
                                            }
                                        }
                                        i7 = 2;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (i7 != 0) {
                            break;
                        }
                    }
                }
            }
            lVarArrG = g();
        }
        if (i6 != 0) {
            a(i6, i7);
        }
        return objP;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object computeIfPresent(Object obj, java.util.function.BiFunction biFunction) {
        return computeIfPresent(obj, BiFunction.VivifiedWrapper.convert(biFunction));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        obj.getClass();
        l[] lVarArr = this.f11276a;
        if (lVarArr != null) {
            p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l lVarA = pVar.a();
                if (lVarA == null) {
                    break;
                }
                Object obj2 = lVarA.f11296c;
                if (obj2 == obj) {
                    return true;
                }
                if (obj2 != null && obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        e eVar = this.f11281f;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this);
        this.f11281f = eVar2;
        return eVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        Object value;
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        l[] lVarArr = this.f11276a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        p pVar = new p(lVarArr, length, 0, length);
        while (true) {
            l lVarA = pVar.a();
            if (lVarA == null) {
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    if (key == null || (value = entry.getValue()) == null || (obj2 = get(key)) == null || (value != obj2 && !value.equals(obj2))) {
                        return false;
                    }
                }
                return true;
            }
            Object obj3 = lVarA.f11296c;
            Object obj4 = map.get(lVarA.f11295b);
            if (obj4 == null || (obj4 != obj3 && !obj4.equals(obj3))) {
                break;
            }
        }
        return false;
    }

    final l[] f(l[] lVarArr, l lVar) {
        l[] lVarArr2;
        int i6;
        if (!(lVar instanceof g) || (lVarArr2 = ((g) lVar).f11287e) == null) {
            return this.f11276a;
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(lVarArr.length) | 32768;
        while (true) {
            if (lVarArr2 != this.f11277b || this.f11276a != lVarArr || (i6 = this.sizeCtl) >= 0 || (i6 >>> f11266h) != iNumberOfLeadingZeros || i6 == iNumberOfLeadingZeros + 1 || i6 == f11265g + iNumberOfLeadingZeros || this.transferIndex <= 0) {
                break;
            }
            if (f11268j.compareAndSwapInt(this, f11269k, i6, i6 + 1)) {
                o(lVarArr, lVarArr2);
                break;
            }
        }
        return lVarArr2;
    }

    @Override // j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final void forEach(BiConsumer biConsumer) {
        biConsumer.getClass();
        l[] lVarArr = this.f11276a;
        if (lVarArr == null) {
            return;
        }
        p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
        while (true) {
            l lVarA = pVar.a();
            if (lVarA == null) {
                return;
            } else {
                biConsumer.n(lVarA.f11295b, lVarA.f11296c);
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ void forEach(java.util.function.BiConsumer biConsumer) {
        forEach(BiConsumer.VivifiedWrapper.convert(biConsumer));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        int length;
        l lVarM;
        Object obj2;
        int iK = k(obj.hashCode());
        l[] lVarArr = this.f11276a;
        if (lVarArr != null && (length = lVarArr.length) > 0 && (lVarM = m(lVarArr, (length - 1) & iK)) != null) {
            int i6 = lVarM.f11294a;
            if (i6 == iK) {
                Object obj3 = lVarM.f11295b;
                if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                    return lVarM.f11296c;
                }
            } else if (i6 < 0) {
                l lVarA = lVarM.a(iK, obj);
                if (lVarA != null) {
                    return lVarA.f11296c;
                }
                return null;
            }
            while (true) {
                lVarM = lVarM.f11297d;
                if (lVarM == null) {
                    break;
                }
                if (lVarM.f11294a == iK && ((obj2 = lVarM.f11295b) == obj || (obj2 != null && obj.equals(obj2)))) {
                    break;
                }
            }
            return lVarM.f11296c;
        }
        return null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? obj2 : obj3;
    }

    final Object h(Object obj, Object obj2, boolean z5) {
        Object obj3;
        Object obj4;
        if (obj == null || obj2 == null) {
            throw null;
        }
        int iK = k(obj.hashCode());
        l[] lVarArrG = this.f11276a;
        int i6 = 0;
        while (true) {
            if (lVarArrG != null) {
                int length = lVarArrG.length;
                if (length != 0) {
                    int i7 = (length - 1) & iK;
                    l lVarM = m(lVarArrG, i7);
                    if (lVarM != null) {
                        int i8 = lVarM.f11294a;
                        if (i8 == -1) {
                            lVarArrG = f(lVarArrG, lVarM);
                        } else {
                            synchronized (lVarM) {
                                if (m(lVarArrG, i7) == lVarM) {
                                    if (i8 >= 0) {
                                        i6 = 1;
                                        l lVar = lVarM;
                                        while (true) {
                                            if (lVar.f11294a == iK && ((obj4 = lVar.f11295b) == obj || (obj4 != null && obj.equals(obj4)))) {
                                                break;
                                            }
                                            l lVar2 = lVar.f11297d;
                                            if (lVar2 == null) {
                                                lVar.f11297d = new l(iK, obj, obj2, null);
                                                break;
                                            }
                                            i6++;
                                            lVar = lVar2;
                                        }
                                        obj3 = lVar.f11296c;
                                        if (!z5) {
                                            lVar.f11296c = obj2;
                                        }
                                    } else if (lVarM instanceof q) {
                                        r rVarF = ((q) lVarM).f(iK, obj, obj2);
                                        if (rVarF != null) {
                                            Object obj5 = rVarF.f11296c;
                                            if (!z5) {
                                                rVarF.f11296c = obj2;
                                            }
                                            obj3 = obj5;
                                        } else {
                                            obj3 = null;
                                        }
                                        i6 = 2;
                                    }
                                }
                                obj3 = null;
                            }
                            if (i6 != 0) {
                                if (i6 >= 8) {
                                    p(lVarArrG, i7);
                                }
                                if (obj3 != null) {
                                    return obj3;
                                }
                            }
                        }
                    } else if (b(lVarArrG, i7, new l(iK, obj, obj2, null))) {
                        break;
                    }
                }
            }
            lVarArrG = g();
        }
        a(1L, i6);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        l[] lVarArr = this.f11276a;
        int iHashCode = 0;
        if (lVarArr != null) {
            p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                l lVarA = pVar.a();
                if (lVarA == null) {
                    break;
                }
                iHashCode += lVarA.f11296c.hashCode() ^ lVarA.f11295b.hashCode();
            }
        }
        return iHashCode;
    }

    final Object i(Object obj, Object obj2, Object obj3) {
        int length;
        int i6;
        l lVarM;
        boolean z5;
        Object obj4;
        r rVarB;
        l lVarR;
        Object obj5;
        int iK = k(obj.hashCode());
        l[] lVarArrF = this.f11276a;
        while (true) {
            if (lVarArrF == null || (length = lVarArrF.length) == 0 || (lVarM = m(lVarArrF, (i6 = (length - 1) & iK))) == null) {
                break;
            }
            int i7 = lVarM.f11294a;
            if (i7 == -1) {
                lVarArrF = f(lVarArrF, lVarM);
            } else {
                synchronized (lVarM) {
                    try {
                        if (m(lVarArrF, i6) == lVarM) {
                            z5 = true;
                            if (i7 >= 0) {
                                l lVar = null;
                                l lVar2 = lVarM;
                                while (true) {
                                    if (lVar2.f11294a == iK && ((obj5 = lVar2.f11295b) == obj || (obj5 != null && obj.equals(obj5)))) {
                                        break;
                                    }
                                    l lVar3 = lVar2.f11297d;
                                    if (lVar3 == null) {
                                        break;
                                    }
                                    lVar = lVar2;
                                    lVar2 = lVar3;
                                }
                                obj4 = lVar2.f11296c;
                                if (obj3 != null && obj3 != obj4 && (obj4 == null || !obj3.equals(obj4))) {
                                    obj4 = null;
                                } else if (obj2 != null) {
                                    lVar2.f11296c = obj2;
                                } else if (lVar != null) {
                                    lVar.f11297d = lVar2.f11297d;
                                } else {
                                    lVarR = lVar2.f11297d;
                                    j(lVarArrF, i6, lVarR);
                                }
                            } else {
                                if (lVarM instanceof q) {
                                    q qVar = (q) lVarM;
                                    r rVar = qVar.f11312e;
                                    if (rVar != null && (rVarB = rVar.b(iK, obj, null)) != null) {
                                        obj4 = rVarB.f11296c;
                                        if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                            if (obj2 != null) {
                                                rVarB.f11296c = obj2;
                                            } else if (qVar.g(rVarB)) {
                                                lVarR = r(qVar.f11313f);
                                                j(lVarArrF, i6, lVarR);
                                            }
                                        }
                                    }
                                }
                                obj4 = null;
                            }
                        }
                        z5 = false;
                        obj4 = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z5) {
                    if (obj4 != null) {
                        if (obj2 == null) {
                            a(-1L, -1);
                        }
                        return obj4;
                    }
                }
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return l() <= 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        i iVar = this.f11279d;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this);
        this.f11279d = iVar2;
        return iVar2;
    }

    final long l() {
        c[] cVarArr = this.f11278c;
        long j6 = this.baseCount;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                if (cVar != null) {
                    j6 += cVar.value;
                }
            }
        }
        return j6;
    }

    @Override // j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        int i6;
        Object objP;
        Object obj3;
        Object obj4 = obj2;
        if (obj == null || obj4 == null || biFunction == null) {
            throw null;
        }
        int iK = k(obj.hashCode());
        l[] lVarArrG = this.f11276a;
        int i7 = 0;
        Object obj5 = null;
        int i8 = 0;
        while (true) {
            if (lVarArrG != null) {
                int length = lVarArrG.length;
                if (length != 0) {
                    int i9 = (length - 1) & iK;
                    l lVarM = m(lVarArrG, i9);
                    i6 = 1;
                    if (lVarM != null) {
                        int i10 = lVarM.f11294a;
                        if (i10 == -1) {
                            lVarArrG = f(lVarArrG, lVarM);
                        } else {
                            synchronized (lVarM) {
                                try {
                                    if (m(lVarArrG, i9) == lVarM) {
                                        if (i10 >= 0) {
                                            l lVar = null;
                                            l lVar2 = lVarM;
                                            int i11 = 1;
                                            while (true) {
                                                if (lVar2.f11294a == iK && ((obj3 = lVar2.f11295b) == obj || (obj3 != null && obj.equals(obj3)))) {
                                                    break;
                                                }
                                                l lVar3 = lVar2.f11297d;
                                                if (lVar3 == null) {
                                                    lVar2.f11297d = new l(iK, obj, obj4, null);
                                                    objP = obj4;
                                                    i8 = 1;
                                                    break;
                                                }
                                                i11++;
                                                lVar = lVar2;
                                                lVar2 = lVar3;
                                            }
                                            objP = biFunction.p(lVar2.f11296c, obj4);
                                            if (objP != null) {
                                                lVar2.f11296c = objP;
                                            } else {
                                                l lVar4 = lVar2.f11297d;
                                                if (lVar != null) {
                                                    lVar.f11297d = lVar4;
                                                } else {
                                                    j(lVarArrG, i9, lVar4);
                                                }
                                                i8 = -1;
                                            }
                                            i7 = i11;
                                            obj5 = objP;
                                        } else if (lVarM instanceof q) {
                                            q qVar = (q) lVarM;
                                            r rVar = qVar.f11312e;
                                            r rVarB = rVar == null ? null : rVar.b(iK, obj, null);
                                            Object objP2 = rVarB == null ? obj4 : biFunction.p(rVarB.f11296c, obj4);
                                            if (objP2 != null) {
                                                if (rVarB != null) {
                                                    rVarB.f11296c = objP2;
                                                    obj5 = objP2;
                                                    i7 = 2;
                                                } else {
                                                    qVar.f(iK, obj, objP2);
                                                    obj5 = objP2;
                                                    i7 = 2;
                                                    i8 = 1;
                                                }
                                            } else if (rVarB != null) {
                                                if (qVar.g(rVarB)) {
                                                    j(lVarArrG, i9, r(qVar.f11313f));
                                                }
                                                obj5 = objP2;
                                                i7 = 2;
                                                i8 = -1;
                                            } else {
                                                obj5 = objP2;
                                                i7 = 2;
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (i7 != 0) {
                                if (i7 >= 8) {
                                    p(lVarArrG, i9);
                                }
                                i6 = i8;
                                obj4 = obj5;
                            }
                        }
                    } else if (b(lVarArrG, i9, new l(iK, obj, obj4, null))) {
                        break;
                    }
                }
            }
            lVarArrG = g();
        }
        if (i6 != 0) {
            a(i6, i7);
        }
        return obj4;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ Object merge(Object obj, Object obj2, java.util.function.BiFunction biFunction) {
        return merge(obj, obj2, BiFunction.VivifiedWrapper.convert(biFunction));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return h(obj, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        q(map.size());
        for (Map.Entry entry : map.entrySet()) {
            h(entry.getKey(), entry.getValue(), false);
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        return h(obj, obj2, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        return i(obj, null, null);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final boolean remove(Object obj, Object obj2) {
        obj.getClass();
        return (obj2 == null || i(obj, null, obj2) == null) ? false : true;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final Object replace(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            throw null;
        }
        return i(obj, obj2, null);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        if (obj == null || obj2 == null || obj3 == null) {
            throw null;
        }
        return i(obj, obj3, obj2) != null;
    }

    @Override // j$.util.concurrent.ConcurrentMap, j$.util.Map
    public final void replaceAll(BiFunction biFunction) {
        biFunction.getClass();
        l[] lVarArr = this.f11276a;
        if (lVarArr == null) {
            return;
        }
        p pVar = new p(lVarArr, lVarArr.length, 0, lVarArr.length);
        while (true) {
            l lVarA = pVar.a();
            if (lVarA == null) {
                return;
            }
            Object obj = lVarA.f11296c;
            Object obj2 = lVarA.f11295b;
            do {
                Object objP = biFunction.p(obj2, obj);
                objP.getClass();
                if (i(obj2, objP, obj) == null) {
                    obj = get(obj2);
                }
            } while (obj != null);
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final /* synthetic */ void replaceAll(java.util.function.BiFunction biFunction) {
        replaceAll(BiFunction.VivifiedWrapper.convert(biFunction));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long jL = l();
        if (jL < 0) {
            return 0;
        }
        if (jL > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) jL;
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        l[] lVarArr = this.f11276a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        p pVar = new p(lVarArr, length, 0, length);
        StringBuilder sb = new StringBuilder("{");
        l lVarA = pVar.a();
        if (lVarA != null) {
            while (true) {
                Object obj = lVarA.f11295b;
                Object obj2 = lVarA.f11296c;
                if (obj == this) {
                    obj = "(this Map)";
                }
                sb.append(obj);
                sb.append('=');
                if (obj2 == this) {
                    obj2 = "(this Map)";
                }
                sb.append(obj2);
                lVarA = pVar.a();
                if (lVarA == null) {
                    break;
                }
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        s sVar = this.f11280e;
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s(this);
        this.f11280e = sVar2;
        return sVar2;
    }
}
