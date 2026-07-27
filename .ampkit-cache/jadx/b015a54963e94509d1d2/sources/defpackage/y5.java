package defpackage;

import android.net.Uri;
import com.bykv.vk.component.ttvideo.player.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.v0;
import defpackage.sd3;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class y5 implements ns0 {
    private static final int[] r;
    private static final int u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f28298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28300c;
    private long d;
    private int e;
    private int f;
    private boolean g;
    private long h;
    private int i;
    private int j;
    private long k;
    private ps0 l;
    private cz3 m;
    private sd3 n;
    private boolean o;
    public static final ts0 p = new ts0() { // from class: x5
        @Override // defpackage.ts0
        public /* synthetic */ ns0[] a(Uri uri, Map map) {
            return ss0.a(this, uri, map);
        }

        @Override // defpackage.ts0
        public final ns0[] b() {
            return y5.m();
        }
    };
    private static final int[] q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final byte[] s = p54.n0("#!AMR\n");
    private static final byte[] t = p54.n0("#!AMR-WB\n");

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        r = iArr;
        u = iArr[8];
    }

    public y5() {
        this(0);
    }

    @EnsuresNonNull({"extractorOutput", "trackOutput"})
    private void f() {
        mf.i(this.m);
        p54.j(this.l);
    }

    private static int g(int i, long j) {
        return (int) (((((long) i) * 8) * C.MICROS_PER_SECOND) / j);
    }

    private sd3 h(long j, boolean z) {
        return new r20(j, this.h, g(this.i, 20000L), this.i, z);
    }

    private int i(int i) throws ParserException {
        if (k(i)) {
            return this.f28300c ? r[i] : q[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Illegal AMR ");
        sb.append(this.f28300c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw ParserException.createForMalformedContainer(sb.toString(), null);
    }

    private boolean j(int i) {
        return !this.f28300c && (i < 12 || i > 14);
    }

    private boolean k(int i) {
        return i >= 0 && i <= 15 && (l(i) || j(i));
    }

    private boolean l(int i) {
        return this.f28300c && (i < 10 || i > 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ns0[] m() {
        return new ns0[]{new y5()};
    }

    @RequiresNonNull({"trackOutput"})
    private void n() {
        if (this.o) {
            return;
        }
        this.o = true;
        boolean z = this.f28300c;
        this.m.d(new v0.b().g0(z ? "audio/amr-wb" : "audio/3gpp").Y(u).J(1).h0(z ? 16000 : 8000).G());
    }

    @RequiresNonNull({"extractorOutput"})
    private void o(long j, int i) {
        int i2;
        if (this.g) {
            return;
        }
        int i3 = this.f28299b;
        if ((i3 & 1) == 0 || j == -1 || !((i2 = this.i) == -1 || i2 == this.e)) {
            sd3.b bVar = new sd3.b(-9223372036854775807L);
            this.n = bVar;
            this.l.p(bVar);
            this.g = true;
            return;
        }
        if (this.j >= 20 || i == -1) {
            sd3 sd3VarH = h(j, (i3 & 2) != 0);
            this.n = sd3VarH;
            this.l.p(sd3VarH);
            this.g = true;
        }
    }

    private static boolean p(os0 os0Var, byte[] bArr) throws IOException {
        os0Var.e();
        byte[] bArr2 = new byte[bArr.length];
        os0Var.o(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    private int q(os0 os0Var) throws IOException {
        os0Var.e();
        os0Var.o(this.f28298a, 0, 1);
        byte b2 = this.f28298a[0];
        if ((b2 & 131) <= 0) {
            return i((b2 >> 3) & 15);
        }
        throw ParserException.createForMalformedContainer("Invalid padding bits for frame header " + ((int) b2), null);
    }

    private boolean r(os0 os0Var) throws IOException {
        byte[] bArr = s;
        if (p(os0Var, bArr)) {
            this.f28300c = false;
            os0Var.m(bArr.length);
            return true;
        }
        byte[] bArr2 = t;
        if (!p(os0Var, bArr2)) {
            return false;
        }
        this.f28300c = true;
        os0Var.m(bArr2.length);
        return true;
    }

    @RequiresNonNull({"trackOutput"})
    private int s(os0 os0Var) throws IOException {
        if (this.f == 0) {
            try {
                int iQ = q(os0Var);
                this.e = iQ;
                this.f = iQ;
                if (this.i == -1) {
                    this.h = os0Var.getPosition();
                    this.i = this.e;
                }
                if (this.i == this.e) {
                    this.j++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iE = this.m.e(os0Var, this.f, true);
        if (iE == -1) {
            return -1;
        }
        int i = this.f - iE;
        this.f = i;
        if (i > 0) {
            return 0;
        }
        this.m.b(this.k + this.d, 1, this.e, 0, null);
        this.d += 20000;
        return 0;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        this.d = 0L;
        this.e = 0;
        this.f = 0;
        if (j != 0) {
            sd3 sd3Var = this.n;
            if (sd3Var instanceof r20) {
                this.k = ((r20) sd3Var).c(j);
                return;
            }
        }
        this.k = 0L;
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.l = ps0Var;
        this.m = ps0Var.f(0, 1);
        ps0Var.s();
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        f();
        if (os0Var.getPosition() == 0 && !r(os0Var)) {
            throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
        }
        n();
        int iS = s(os0Var);
        o(os0Var.getLength(), iS);
        return iS;
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        return r(os0Var);
    }

    @Override // defpackage.ns0
    public void release() {
    }

    public y5(int i) {
        this.f28299b = (i & 2) != 0 ? i | 1 : i;
        this.f28298a = new byte[1];
        this.i = -1;
    }
}
