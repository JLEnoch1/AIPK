package defpackage;

import android.net.Uri;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.ParserException;
import defpackage.c14;
import defpackage.sd3;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m5 implements ns0 {
    public static final ts0 m = new ts0() { // from class: l5
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return m5.i();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n5 f24095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f24096c;
    private final cq2 d;
    private final bq2 e;
    private ps0 f;
    private long g;
    private long h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;

    public m5() {
        this(0);
    }

    private void f(os0 os0Var) throws IOException {
        int iH;
        if (this.j) {
            return;
        }
        this.i = -1;
        os0Var.e();
        long j = 0;
        if (os0Var.getPosition() == 0) {
            k(os0Var);
        }
        int i = 0;
        int i2 = 0;
        do {
            try {
                if (!os0Var.c(this.d.e(), 0, 2, true)) {
                    break;
                }
                this.d.S(0);
                if (!n5.m(this.d.L())) {
                    break;
                }
                if (!os0Var.c(this.d.e(), 0, 4, true)) {
                    break;
                }
                this.e.p(14);
                iH = this.e.h(13);
                if (iH <= 6) {
                    this.j = true;
                    throw ParserException.createForMalformedContainer("Malformed ADTS stream", null);
                }
                j += (long) iH;
                i2++;
                if (i2 == 1000) {
                    break;
                }
            } catch (EOFException unused) {
            }
        } while (os0Var.n(iH - 6, true));
        i = i2;
        os0Var.e();
        if (i > 0) {
            this.i = (int) (j / ((long) i));
        } else {
            this.i = -1;
        }
        this.j = true;
    }

    private static int g(int i, long j) {
        return (int) (((((long) i) * 8) * C.MICROS_PER_SECOND) / j);
    }

    private sd3 h(long j, boolean z) {
        return new r20(j, this.h, g(this.i, this.f24095b.k()), this.i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] i() {
        return new ns0[]{new m5()};
    }

    @RequiresNonNull({"extractorOutput"})
    private void j(long j, boolean z) {
        if (this.l) {
            return;
        }
        boolean z2 = (this.f24094a & 1) != 0 && this.i > 0;
        if (z2 && this.f24095b.k() == -9223372036854775807L && !z) {
            return;
        }
        if (!z2 || this.f24095b.k() == -9223372036854775807L) {
            this.f.p(new sd3.b(-9223372036854775807L));
        } else {
            this.f.p(h(j, (this.f24094a & 2) != 0));
        }
        this.l = true;
    }

    private int k(os0 os0Var) throws IOException {
        int i = 0;
        while (true) {
            os0Var.o(this.d.e(), 0, 10);
            this.d.S(0);
            if (this.d.I() != 4801587) {
                break;
            }
            this.d.T(3);
            int iE = this.d.E();
            i += iE + 10;
            os0Var.k(iE);
        }
        os0Var.e();
        os0Var.k(i);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        this.k = false;
        this.f24095b.c();
        this.g = j2;
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.f = ps0Var;
        this.f24095b.d(ps0Var, new c14.d(0, 1));
        ps0Var.s();
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        mf.i(this.f);
        long length = os0Var.getLength();
        int i = this.f24094a;
        if (((i & 2) == 0 && ((i & 1) == 0 || length == -1)) ? false : true) {
            f(os0Var);
        }
        int i2 = os0Var.read(this.f24096c.e(), 0, 2048);
        boolean z = i2 == -1;
        j(length, z);
        if (z) {
            return -1;
        }
        this.f24096c.S(0);
        this.f24096c.R(i2);
        if (!this.k) {
            this.f24095b.f(this.g, 4);
            this.k = true;
        }
        this.f24095b.a(this.f24096c);
        return 0;
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        int iK = k(os0Var);
        int i = iK;
        int i2 = 0;
        int i3 = 0;
        do {
            os0Var.o(this.d.e(), 0, 2);
            this.d.S(0);
            if (n5.m(this.d.L())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                os0Var.o(this.d.e(), 0, 4);
                this.e.p(14);
                int iH = this.e.h(13);
                if (iH <= 6) {
                    i++;
                    os0Var.e();
                    os0Var.k(i);
                } else {
                    os0Var.k(iH - 6);
                    i3 += iH;
                }
            } else {
                i++;
                os0Var.e();
                os0Var.k(i);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iK < 8192);
        return false;
    }

    @Override // defpackage.ns0
    public void release() {
    }

    public m5(int i) {
        this.f24094a = (i & 2) != 0 ? i | 1 : i;
        this.f24095b = new n5(true);
        this.f24096c = new cq2(2048);
        this.i = -1;
        this.h = -1L;
        cq2 cq2Var = new cq2(10);
        this.d = cq2Var;
        this.e = new bq2(cq2Var.e());
    }
}
