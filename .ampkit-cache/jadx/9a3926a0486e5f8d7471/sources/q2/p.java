package q2;

import com.google.android.exoplayer2.util.s0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f13043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f13045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a[] f13046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f13049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a[] f13050h;

    public p(boolean z5, int i6) {
        this(z5, i6, 0);
    }

    @Override // q2.b
    public synchronized void a(a aVar) {
        a[] aVarArr = this.f13046d;
        aVarArr[0] = aVar;
        b(aVarArr);
    }

    @Override // q2.b
    public synchronized void b(a[] aVarArr) {
        int i6 = this.f13049g;
        int length = aVarArr.length + i6;
        a[] aVarArr2 = this.f13050h;
        if (length >= aVarArr2.length) {
            this.f13050h = (a[]) Arrays.copyOf(aVarArr2, Math.max(aVarArr2.length * 2, i6 + aVarArr.length));
        }
        for (a aVar : aVarArr) {
            a[] aVarArr3 = this.f13050h;
            int i7 = this.f13049g;
            this.f13049g = i7 + 1;
            aVarArr3[i7] = aVar;
        }
        this.f13048f -= aVarArr.length;
        notifyAll();
    }

    @Override // q2.b
    public synchronized void c() {
        int i6 = 0;
        int iMax = Math.max(0, s0.l(this.f13047e, this.f13044b) - this.f13048f);
        int i7 = this.f13049g;
        if (iMax >= i7) {
            return;
        }
        if (this.f13045c != null) {
            int i8 = i7 - 1;
            while (i6 <= i8) {
                a aVar = (a) com.google.android.exoplayer2.util.a.e(this.f13050h[i6]);
                if (aVar.f12936a == this.f13045c) {
                    i6++;
                } else {
                    a aVar2 = (a) com.google.android.exoplayer2.util.a.e(this.f13050h[i8]);
                    if (aVar2.f12936a != this.f13045c) {
                        i8--;
                    } else {
                        a[] aVarArr = this.f13050h;
                        aVarArr[i6] = aVar2;
                        aVarArr[i8] = aVar;
                        i8--;
                        i6++;
                    }
                }
            }
            iMax = Math.max(iMax, i6);
            if (iMax >= this.f13049g) {
                return;
            }
        }
        Arrays.fill(this.f13050h, iMax, this.f13049g, (Object) null);
        this.f13049g = iMax;
    }

    @Override // q2.b
    public synchronized a d() {
        a aVar;
        this.f13048f++;
        int i6 = this.f13049g;
        if (i6 > 0) {
            a[] aVarArr = this.f13050h;
            int i7 = i6 - 1;
            this.f13049g = i7;
            aVar = (a) com.google.android.exoplayer2.util.a.e(aVarArr[i7]);
            this.f13050h[this.f13049g] = null;
        } else {
            aVar = new a(new byte[this.f13044b], 0);
        }
        return aVar;
    }

    @Override // q2.b
    public int e() {
        return this.f13044b;
    }

    public synchronized int f() {
        return this.f13048f * this.f13044b;
    }

    public synchronized void g() {
        if (this.f13043a) {
            h(0);
        }
    }

    public synchronized void h(int i6) {
        boolean z5 = i6 < this.f13047e;
        this.f13047e = i6;
        if (z5) {
            c();
        }
    }

    public p(boolean z5, int i6, int i7) {
        com.google.android.exoplayer2.util.a.a(i6 > 0);
        com.google.android.exoplayer2.util.a.a(i7 >= 0);
        this.f13043a = z5;
        this.f13044b = i6;
        this.f13049g = i7;
        this.f13050h = new a[i7 + 100];
        if (i7 > 0) {
            this.f13045c = new byte[i7 * i6];
            for (int i8 = 0; i8 < i7; i8++) {
                this.f13050h[i8] = new a(this.f13045c, i8 * i6);
            }
        } else {
            this.f13045c = null;
        }
        this.f13046d = new a[1];
    }
}
