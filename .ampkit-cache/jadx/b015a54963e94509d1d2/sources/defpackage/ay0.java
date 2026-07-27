package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.metadata.Metadata;
import defpackage.by0;
import defpackage.cy0;
import defpackage.sd3;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ay0 implements ns0 {
    public static final ts0 o = new ts0() { // from class: zx0
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return ay0.j();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f1937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f1938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1939c;
    private final by0.a d;
    private ps0 e;
    private cz3 f;
    private int g;

    @Nullable
    private Metadata h;
    private fy0 i;
    private int j;
    private int k;
    private yx0 l;
    private int m;
    private long n;

    public ay0() {
        this(0);
    }

    private long f(cq2 cq2Var, boolean z) {
        boolean zD;
        mf.e(this.i);
        int iF = cq2Var.f();
        while (iF <= cq2Var.g() - 16) {
            cq2Var.S(iF);
            if (by0.d(cq2Var, this.i, this.k, this.d)) {
                cq2Var.S(iF);
                return this.d.f2310a;
            }
            iF++;
        }
        if (!z) {
            cq2Var.S(iF);
            return -1L;
        }
        while (iF <= cq2Var.g() - this.j) {
            cq2Var.S(iF);
            try {
                zD = by0.d(cq2Var, this.i, this.k, this.d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (cq2Var.f() <= cq2Var.g() ? zD : false) {
                cq2Var.S(iF);
                return this.d.f2310a;
            }
            iF++;
        }
        cq2Var.S(cq2Var.g());
        return -1L;
    }

    private void g(os0 os0Var) throws IOException {
        this.k = cy0.b(os0Var);
        ((ps0) p54.j(this.e)).p(h(os0Var.getPosition(), os0Var.getLength()));
        this.g = 5;
    }

    private sd3 h(long j, long j2) {
        mf.e(this.i);
        fy0 fy0Var = this.i;
        if (fy0Var.k != null) {
            return new ey0(fy0Var, j);
        }
        if (j2 == -1 || fy0Var.j <= 0) {
            return new sd3.b(fy0Var.f());
        }
        yx0 yx0Var = new yx0(fy0Var, this.k, j, j2);
        this.l = yx0Var;
        return yx0Var.b();
    }

    private void i(os0 os0Var) throws IOException {
        byte[] bArr = this.f1937a;
        os0Var.o(bArr, 0, bArr.length);
        os0Var.e();
        this.g = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] j() {
        return new ns0[]{new ay0()};
    }

    private void k() {
        ((cz3) p54.j(this.f)).b((this.n * C.MICROS_PER_SECOND) / ((long) ((fy0) p54.j(this.i)).e), 1, this.m, 0, null);
    }

    private int l(os0 os0Var, my2 my2Var) throws IOException {
        boolean z;
        mf.e(this.f);
        mf.e(this.i);
        yx0 yx0Var = this.l;
        if (yx0Var != null && yx0Var.d()) {
            return this.l.c(os0Var, my2Var);
        }
        if (this.n == -1) {
            this.n = by0.i(os0Var, this.i);
            return 0;
        }
        int iG = this.f1938b.g();
        if (iG < 32768) {
            int i = os0Var.read(this.f1938b.e(), iG, 32768 - iG);
            z = i == -1;
            if (!z) {
                this.f1938b.R(iG + i);
            } else if (this.f1938b.a() == 0) {
                k();
                return -1;
            }
        } else {
            z = false;
        }
        int iF = this.f1938b.f();
        int i2 = this.m;
        int i3 = this.j;
        if (i2 < i3) {
            cq2 cq2Var = this.f1938b;
            cq2Var.T(Math.min(i3 - i2, cq2Var.a()));
        }
        long jF = f(this.f1938b, z);
        int iF2 = this.f1938b.f() - iF;
        this.f1938b.S(iF);
        this.f.a(this.f1938b, iF2);
        this.m += iF2;
        if (jF != -1) {
            k();
            this.m = 0;
            this.n = jF;
        }
        if (this.f1938b.a() < 16) {
            int iA = this.f1938b.a();
            System.arraycopy(this.f1938b.e(), this.f1938b.f(), this.f1938b.e(), 0, iA);
            this.f1938b.S(0);
            this.f1938b.R(iA);
        }
        return 0;
    }

    private void m(os0 os0Var) throws IOException {
        this.h = cy0.d(os0Var, !this.f1939c);
        this.g = 1;
    }

    private void n(os0 os0Var) throws IOException {
        cy0.a aVar = new cy0.a(this.i);
        boolean zE = false;
        while (!zE) {
            zE = cy0.e(os0Var, aVar);
            this.i = (fy0) p54.j(aVar.f19971a);
        }
        mf.e(this.i);
        this.j = Math.max(this.i.f21397c, 6);
        ((cz3) p54.j(this.f)).d(this.i.g(this.f1937a, this.h));
        this.g = 4;
    }

    private void o(os0 os0Var) throws IOException {
        cy0.i(os0Var);
        this.g = 3;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        if (j == 0) {
            this.g = 0;
        } else {
            yx0 yx0Var = this.l;
            if (yx0Var != null) {
                yx0Var.h(j2);
            }
        }
        this.n = j2 != 0 ? -1L : 0L;
        this.m = 0;
        this.f1938b.O(0);
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.e = ps0Var;
        this.f = ps0Var.f(0, 1);
        ps0Var.s();
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        int i = this.g;
        if (i == 0) {
            m(os0Var);
            return 0;
        }
        if (i == 1) {
            i(os0Var);
            return 0;
        }
        if (i == 2) {
            o(os0Var);
            return 0;
        }
        if (i == 3) {
            n(os0Var);
            return 0;
        }
        if (i == 4) {
            g(os0Var);
            return 0;
        }
        if (i == 5) {
            return l(os0Var, my2Var);
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        cy0.c(os0Var, false);
        return cy0.a(os0Var);
    }

    @Override // defpackage.ns0
    public void release() {
    }

    public ay0(int i) {
        this.f1937a = new byte[42];
        this.f1938b = new cq2(new byte[32768], 0);
        this.f1939c = (i & 1) != 0;
        this.d = new by0.a();
        this.g = 0;
    }
}
