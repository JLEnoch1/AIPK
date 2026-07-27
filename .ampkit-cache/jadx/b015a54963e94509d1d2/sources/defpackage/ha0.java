package defpackage;

import androidx.annotation.Nullable;
import defpackage.u5;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class ha0 implements u5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f21792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final byte[] f21794c;
    private int d;
    private int e;
    private int f;
    private t5[] g;

    public ha0(boolean z, int i) {
        this(z, i, 0);
    }

    @Override // defpackage.u5
    public synchronized void a(@Nullable u5.a aVar) {
        while (aVar != null) {
            t5[] t5VarArr = this.g;
            int i = this.f;
            this.f = i + 1;
            t5VarArr[i] = aVar.a();
            this.e--;
            aVar = aVar.next();
        }
        notifyAll();
    }

    @Override // defpackage.u5
    public synchronized t5 b() {
        t5 t5Var;
        this.e++;
        int i = this.f;
        if (i > 0) {
            t5[] t5VarArr = this.g;
            int i2 = i - 1;
            this.f = i2;
            t5Var = (t5) mf.e(t5VarArr[i2]);
            this.g[this.f] = null;
        } else {
            t5Var = new t5(new byte[this.f21793b], 0);
            int i3 = this.e;
            t5[] t5VarArr2 = this.g;
            if (i3 > t5VarArr2.length) {
                this.g = (t5[]) Arrays.copyOf(t5VarArr2, t5VarArr2.length * 2);
            }
        }
        return t5Var;
    }

    @Override // defpackage.u5
    public synchronized void c(t5 t5Var) {
        t5[] t5VarArr = this.g;
        int i = this.f;
        this.f = i + 1;
        t5VarArr[i] = t5Var;
        this.e--;
        notifyAll();
    }

    @Override // defpackage.u5
    public synchronized void d() {
        int i = 0;
        int iMax = Math.max(0, p54.l(this.d, this.f21793b) - this.e);
        int i2 = this.f;
        if (iMax >= i2) {
            return;
        }
        if (this.f21794c != null) {
            int i3 = i2 - 1;
            while (i <= i3) {
                t5 t5Var = (t5) mf.e(this.g[i]);
                if (t5Var.f26388a == this.f21794c) {
                    i++;
                } else {
                    t5 t5Var2 = (t5) mf.e(this.g[i3]);
                    if (t5Var2.f26388a != this.f21794c) {
                        i3--;
                    } else {
                        t5[] t5VarArr = this.g;
                        t5VarArr[i] = t5Var2;
                        t5VarArr[i3] = t5Var;
                        i3--;
                        i++;
                    }
                }
            }
            iMax = Math.max(iMax, i);
            if (iMax >= this.f) {
                return;
            }
        }
        Arrays.fill(this.g, iMax, this.f, (Object) null);
        this.f = iMax;
    }

    @Override // defpackage.u5
    public int e() {
        return this.f21793b;
    }

    public synchronized int f() {
        return this.e * this.f21793b;
    }

    public synchronized void g() {
        if (this.f21792a) {
            h(0);
        }
    }

    public synchronized void h(int i) {
        boolean z = i < this.d;
        this.d = i;
        if (z) {
            d();
        }
    }

    public ha0(boolean z, int i, int i2) {
        mf.a(i > 0);
        mf.a(i2 >= 0);
        this.f21792a = z;
        this.f21793b = i;
        this.f = i2;
        this.g = new t5[i2 + 100];
        if (i2 <= 0) {
            this.f21794c = null;
            return;
        }
        this.f21794c = new byte[i2 * i];
        for (int i3 = 0; i3 < i2; i3++) {
            this.g[i3] = new t5(this.f21794c, i3 * i);
        }
    }
}
