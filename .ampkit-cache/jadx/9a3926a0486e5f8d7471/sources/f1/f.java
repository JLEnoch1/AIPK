package f1;

import c1.a0;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.r;
import com.google.android.exoplayer2.util.y;
import f1.e;

/* JADX INFO: loaded from: classes.dex */
final class f extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f9996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f9997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10001g;

    public f(a0 a0Var) {
        super(a0Var);
        this.f9996b = new y(r.f4780a);
        this.f9997c = new y(4);
    }

    @Override // f1.e
    protected boolean b(y yVar) throws e.a {
        int iA = yVar.A();
        int i6 = (iA >> 4) & 15;
        int i7 = iA & 15;
        if (i7 == 7) {
            this.f10001g = i6;
            return i6 != 5;
        }
        StringBuilder sb = new StringBuilder(39);
        sb.append("Video format not supported: ");
        sb.append(i7);
        throw new e.a(sb.toString());
    }

    @Override // f1.e
    protected boolean c(y yVar, long j6) throws f1 {
        int iA = yVar.A();
        long jL = j6 + (((long) yVar.l()) * 1000);
        if (iA == 0 && !this.f9999e) {
            y yVar2 = new y(new byte[yVar.a()]);
            yVar.i(yVar2.c(), 0, yVar.a());
            s2.a aVarB = s2.a.b(yVar2);
            this.f9998d = aVarB.f13435b;
            this.f9995a.e(new s0.b().e0("video/avc").j0(aVarB.f13436c).Q(aVarB.f13437d).a0(aVarB.f13438e).T(aVarB.f13434a).E());
            this.f9999e = true;
            return false;
        }
        if (iA != 1 || !this.f9999e) {
            return false;
        }
        int i6 = this.f10001g == 1 ? 1 : 0;
        if (!this.f10000f && i6 == 0) {
            return false;
        }
        byte[] bArrC = this.f9997c.c();
        bArrC[0] = 0;
        bArrC[1] = 0;
        bArrC[2] = 0;
        int i7 = 4 - this.f9998d;
        int i8 = 0;
        while (yVar.a() > 0) {
            yVar.i(this.f9997c.c(), i7, this.f9998d);
            this.f9997c.M(0);
            int iE = this.f9997c.E();
            this.f9996b.M(0);
            this.f9995a.a(this.f9996b, 4);
            this.f9995a.a(yVar, iE);
            i8 = i8 + 4 + iE;
        }
        this.f9995a.d(jL, i6, i8, 0, null);
        this.f10000f = true;
        return true;
    }
}
