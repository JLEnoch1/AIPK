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
public final class dc<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f8791c;
    private int d;
    private int e;
    private int f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long[] f8789a = new long[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    T[] f8790b = (T[]) new Object[0];
    private double g = 0.75d;

    static final class a extends Lambda implements c31<db<? extends T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref$IntRef f8793b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f8794c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Ref$IntRef ref$IntRef, int i) {
            super(0);
            this.f8793b = ref$IntRef;
            this.f8794c = i;
        }

        @Override // defpackage.c31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final db<T> invoke() {
            Ref$IntRef ref$IntRef = this.f8793b;
            int i = ref$IntRef.element;
            if (i < this.f8794c) {
                ref$IntRef.element = i + 1;
                while (true) {
                    Ref$IntRef ref$IntRef2 = this.f8793b;
                    int i2 = ref$IntRef2.element;
                    if (i2 >= this.f8794c) {
                        break;
                    }
                    dc dcVar = dc.this;
                    long j = dcVar.f8789a[i2];
                    if (j != 0) {
                        T t = dcVar.f8790b[i2];
                        pn1.c(t);
                        return de.a(j, t);
                    }
                    ref$IntRef2.element = i2 + 1;
                }
            }
            Ref$IntRef ref$IntRef3 = this.f8793b;
            int i3 = ref$IntRef3.element;
            int i4 = this.f8794c;
            if (i3 != i4) {
                return null;
            }
            dc dcVar2 = dc.this;
            if (!dcVar2.f8791c) {
                return null;
            }
            ref$IntRef3.element = i3 + 1;
            T t2 = dcVar2.f8790b[i4];
            pn1.c(t2);
            return de.a(0L, t2);
        }
    }

    public dc() {
        a(4);
    }

    public final boolean a() {
        return c() == 0;
    }

    public final nh3<db<T>> b() {
        int i = this.e + 1;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1;
        return SequencesKt__SequencesKt.g(new a(ref$IntRef, i));
    }

    public final int c() {
        return this.d + (this.f8791c ? 1 : 0);
    }

    public final T a(long j, T t) {
        int i = this.e;
        if (j == 0) {
            this.f8791c = true;
            T[] tArr = this.f8790b;
            int i2 = i + 1;
            T t2 = tArr[i2];
            tArr[i2] = t;
            return t2;
        }
        long[] jArr = this.f8789a;
        int iA = cx.f8772a.a(j) & i;
        long j2 = jArr[iA];
        while (j2 != 0) {
            if (j2 == j) {
                T[] tArr2 = this.f8790b;
                T t3 = tArr2[iA];
                tArr2[iA] = t;
                return t3;
            }
            iA = (iA + 1) & i;
            j2 = jArr[iA];
        }
        if (this.d == this.f) {
            a(iA, j, t);
        } else {
            jArr[iA] = j;
            this.f8790b[iA] = t;
        }
        this.d++;
        return null;
    }

    private final void b(int i) {
        long[] jArr = this.f8789a;
        T[] tArr = this.f8790b;
        int i2 = i + 1;
        try {
            this.f8789a = new long[i2];
            this.f8790b = (T[]) new Object[i2];
            this.f = cx.f8772a.b(i, this.g);
            this.e = i - 1;
        } catch (OutOfMemoryError e) {
            this.f8789a = jArr;
            this.f8790b = tArr;
            fq3 fq3Var = fq3.f20885a;
            String str = String.format(Locale.ROOT, "Not enough memory to allocate buffers for rehashing: %,d -> %,d", Arrays.copyOf(new Object[]{Integer.valueOf(this.e + 1), Integer.valueOf(i)}, 2));
            pn1.e(str, "java.lang.String.format(locale, format, *args)");
            throw new RuntimeException(str, e);
        }
    }

    public final T a(long j) {
        if (j == 0) {
            if (this.f8791c) {
                return this.f8790b[this.e + 1];
            }
            return null;
        }
        long[] jArr = this.f8789a;
        int i = this.e;
        int iA = cx.f8772a.a(j) & i;
        long j2 = jArr[iA];
        while (j2 != 0) {
            if (j2 == j) {
                return this.f8790b[iA];
            }
            iA = (iA + 1) & i;
            j2 = jArr[iA];
        }
        return null;
    }

    public final void a(int i) {
        if (i > this.f) {
            long[] jArr = this.f8789a;
            T[] tArr = this.f8790b;
            b(cx.f8772a.a(i, this.g));
            if (a()) {
                return;
            }
            a(jArr, tArr);
        }
    }

    private final void a(long[] jArr, T[] tArr) {
        int i;
        long[] jArr2 = this.f8789a;
        T[] tArr2 = this.f8790b;
        int i2 = this.e;
        int length = jArr.length - 1;
        jArr2[jArr2.length - 1] = jArr[length];
        tArr2[tArr2.length - 1] = tArr[length];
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
                    if (jArr2[i] == 0) {
                        break;
                    } else {
                        iA = i + 1;
                    }
                }
                jArr2[i] = j;
                tArr2[i] = tArr[length];
            }
        }
    }

    private final void a(int i, long j, T t) {
        long[] jArr = this.f8789a;
        T[] tArr = this.f8790b;
        b(cx.f8772a.a(this.e + 1, c(), this.g));
        jArr[i] = j;
        tArr[i] = t;
        a(jArr, tArr);
    }
}
