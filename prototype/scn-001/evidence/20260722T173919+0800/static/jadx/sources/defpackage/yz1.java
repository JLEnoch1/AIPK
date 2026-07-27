package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class yz1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a<T>[] f28561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f28563c;
    private int d;

    static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f28564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        T f28565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a<T> f28566c;

        a(long j, T t, a<T> aVar) {
            this.f28564a = j;
            this.f28565b = t;
            this.f28566c = aVar;
        }
    }

    public yz1() {
        this(16);
    }

    public void a() {
        this.d = 0;
        Arrays.fill(this.f28561a, (Object) null);
    }

    public T b(long j) {
        for (a<T> aVar = this.f28561a[((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f28562b]; aVar != null; aVar = aVar.f28566c) {
            if (aVar.f28564a == j) {
                return aVar.f28565b;
            }
        }
        return null;
    }

    public T c(long j, T t) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f28562b;
        a<T> aVar = this.f28561a[i];
        for (a<T> aVar2 = aVar; aVar2 != null; aVar2 = aVar2.f28566c) {
            if (aVar2.f28564a == j) {
                T t2 = aVar2.f28565b;
                aVar2.f28565b = t;
                return t2;
            }
        }
        this.f28561a[i] = new a<>(j, t, aVar);
        int i2 = this.d + 1;
        this.d = i2;
        if (i2 <= this.f28563c) {
            return null;
        }
        f(this.f28562b * 2);
        return null;
    }

    public T d(long j) {
        int i = ((((int) j) ^ ((int) (j >>> 32))) & Integer.MAX_VALUE) % this.f28562b;
        a<T> aVar = this.f28561a[i];
        a<T> aVar2 = null;
        while (aVar != null) {
            a<T> aVar3 = aVar.f28566c;
            if (aVar.f28564a == j) {
                if (aVar2 == null) {
                    this.f28561a[i] = aVar3;
                } else {
                    aVar2.f28566c = aVar3;
                }
                this.d--;
                return aVar.f28565b;
            }
            aVar2 = aVar;
            aVar = aVar3;
        }
        return null;
    }

    public void e(int i) {
        f((i * 5) / 3);
    }

    public void f(int i) {
        a<T>[] aVarArr = new a[i];
        int length = this.f28561a.length;
        for (int i2 = 0; i2 < length; i2++) {
            a<T> aVar = this.f28561a[i2];
            while (aVar != null) {
                long j = aVar.f28564a;
                int i3 = ((((int) (j >>> 32)) ^ ((int) j)) & Integer.MAX_VALUE) % i;
                a<T> aVar2 = aVar.f28566c;
                aVar.f28566c = aVarArr[i3];
                aVarArr[i3] = aVar;
                aVar = aVar2;
            }
        }
        this.f28561a = aVarArr;
        this.f28562b = i;
        this.f28563c = (i * 4) / 3;
    }

    public yz1(int i) {
        this.f28562b = i;
        this.f28563c = (i * 4) / 3;
        this.f28561a = new a[i];
    }
}
