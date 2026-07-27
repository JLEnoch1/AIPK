package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.c31;
import defpackage.fq3;
import defpackage.nh3;
import defpackage.pn1;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.sequences.SequencesKt__SequencesKt;

/* JADX INFO: loaded from: classes3.dex */
public final class da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long[] f8781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f8782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f8783c;
    private int d;
    private int e;
    private int f;
    private double g;

    public interface a {
        void a(long j, long j2);
    }

    static final class b extends Lambda implements c31<cz> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref$IntRef f8785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f8786c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref$IntRef ref$IntRef, int i) {
            super(0);
            this.f8785b = ref$IntRef;
            this.f8786c = i;
        }

        @Override // defpackage.c31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final cz invoke() {
            Ref$IntRef ref$IntRef = this.f8785b;
            int i = ref$IntRef.element;
            if (i < this.f8786c) {
                ref$IntRef.element = i + 1;
                while (true) {
                    Ref$IntRef ref$IntRef2 = this.f8785b;
                    int i2 = ref$IntRef2.element;
                    if (i2 >= this.f8786c) {
                        break;
                    }
                    da daVar = da.this;
                    long j = daVar.f8781a[i2];
                    if (j != 0) {
                        return de.a(j, daVar.f8782b[i2]);
                    }
                    ref$IntRef2.element = i2 + 1;
                }
            }
            Ref$IntRef ref$IntRef3 = this.f8785b;
            int i3 = ref$IntRef3.element;
            int i4 = this.f8786c;
            if (i3 != i4) {
                return null;
            }
            da daVar2 = da.this;
            if (!daVar2.f8783c) {
                return null;
            }
            ref$IntRef3.element = i3 + 1;
            return de.a(0L, daVar2.f8782b[i4]);
        }
    }

    public da() {
        this(0, 1);
    }

    public da(int i) {
        this.f8781a = new long[0];
        this.f8782b = new long[0];
        this.g = 0.75d;
        a(i);
    }

    public final boolean a() {
        return d() == 0;
    }

    public final long b(long j) {
        int iA = a(j);
        if (iA != -1) {
            return this.f8782b[iA];
        }
        throw new IllegalArgumentException(("Unknown key " + j).toString());
    }

    public final void c() {
        this.d = 0;
        this.f8783c = false;
        b(cx.f8772a.a(4, this.g));
    }

    public final int d() {
        return this.d + (this.f8783c ? 1 : 0);
    }

    public final long a(long j, long j2) {
        int i = this.e;
        if (j == 0) {
            this.f8783c = true;
            long[] jArr = this.f8782b;
            int i2 = i + 1;
            long j3 = jArr[i2];
            jArr[i2] = j2;
            return j3;
        }
        long[] jArr2 = this.f8781a;
        int iA = cx.f8772a.a(j) & i;
        long j4 = jArr2[iA];
        while (j4 != 0) {
            if (j4 == j) {
                long[] jArr3 = this.f8782b;
                long j5 = jArr3[iA];
                jArr3[iA] = j2;
                return j5;
            }
            iA = (iA + 1) & i;
            j4 = jArr2[iA];
        }
        if (this.d == this.f) {
            a(iA, j, j2);
        } else {
            jArr2[iA] = j;
            this.f8782b[iA] = j2;
        }
        this.d++;
        return 0L;
    }

    public final nh3<cz> b() {
        int i = this.e + 1;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1;
        return SequencesKt__SequencesKt.g(new b(ref$IntRef, i));
    }

    public /* synthetic */ da(int i, int i2) {
        this((i2 & 1) != 0 ? 4 : i);
    }

    private final void b(int i) {
        long[] jArr = this.f8781a;
        long[] jArr2 = this.f8782b;
        int i2 = i + 1;
        try {
            this.f8781a = new long[i2];
            this.f8782b = new long[i2];
            this.f = cx.f8772a.b(i, this.g);
            this.e = i - 1;
        } catch (OutOfMemoryError e) {
            this.f8781a = jArr;
            this.f8782b = jArr2;
            fq3 fq3Var = fq3.f20885a;
            String str = String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.e + 1), Integer.valueOf(i)}, 2));
            pn1.e(str, "java.lang.String.format(locale, format, *args)");
            throw new RuntimeException(str, e);
        }
    }

    public final int a(long j) {
        if (j == 0) {
            if (this.f8783c) {
                return this.e + 1;
            }
            return -1;
        }
        long[] jArr = this.f8781a;
        int i = this.e;
        int iA = cx.f8772a.a(j) & i;
        long j2 = jArr[iA];
        while (j2 != 0) {
            if (j2 == j) {
                return iA;
            }
            iA = (iA + 1) & i;
            j2 = jArr[iA];
        }
        return -1;
    }

    public final void a(a aVar) {
        long j;
        pn1.f(aVar, "forEachCallback");
        int i = this.e + 1;
        int i2 = -1;
        while (true) {
            if (i2 < i) {
                do {
                    i2++;
                    if (i2 < i) {
                        j = this.f8781a[i2];
                    }
                } while (j == 0);
                aVar.a(j, this.f8782b[i2]);
            }
            if (i2 != i || !this.f8783c) {
                return;
            }
            i2++;
            aVar.a(0L, this.f8782b[i]);
        }
    }

    public final void a(int i) {
        if (i > this.f) {
            long[] jArr = this.f8781a;
            long[] jArr2 = this.f8782b;
            b(cx.f8772a.a(i, this.g));
            if (a()) {
                return;
            }
            a(jArr, jArr2);
        }
    }

    private final void a(long[] jArr, long[] jArr2) {
        int i;
        long[] jArr3 = this.f8781a;
        long[] jArr4 = this.f8782b;
        int i2 = this.e;
        int length = jArr.length - 1;
        jArr3[jArr3.length - 1] = jArr[length];
        jArr4[jArr4.length - 1] = jArr2[length];
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            long j = jArr[length];
            if (j != 0) {
                int iA = cx.f8772a.a(j);
                while (true) {
                    i = iA & i2;
                    if (jArr3[i] == 0) {
                        break;
                    } else {
                        iA = i + 1;
                    }
                }
                jArr3[i] = j;
                jArr4[i] = jArr2[length];
            }
        }
    }

    private final void a(int i, long j, long j2) {
        long[] jArr = this.f8781a;
        long[] jArr2 = this.f8782b;
        b(cx.f8772a.a(this.e + 1, d(), this.g));
        jArr[i] = j;
        jArr2[i] = j2;
        a(jArr, jArr2);
    }
}
