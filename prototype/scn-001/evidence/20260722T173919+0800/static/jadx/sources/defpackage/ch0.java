package defpackage;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import defpackage.c14;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ch0 implements c14.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<v0> f2490b;

    public ch0(int i) {
        this(i, ImmutableList.of());
    }

    private de3 c(c14.b bVar) {
        return new de3(e(bVar));
    }

    private z44 d(c14.b bVar) {
        return new z44(e(bVar));
    }

    private List<v0> e(c14.b bVar) {
        String str;
        int i;
        if (f(32)) {
            return this.f2490b;
        }
        cq2 cq2Var = new cq2(bVar.d);
        List<v0> arrayList = this.f2490b;
        while (cq2Var.a() > 0) {
            int iF = cq2Var.F();
            int iF2 = cq2Var.f() + cq2Var.F();
            if (iF == 134) {
                arrayList = new ArrayList<>();
                int iF3 = cq2Var.F() & 31;
                for (int i2 = 0; i2 < iF3; i2++) {
                    String strC = cq2Var.C(3);
                    int iF4 = cq2Var.F();
                    boolean z = (iF4 & 128) != 0;
                    if (z) {
                        i = iF4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bF = (byte) cq2Var.F();
                    cq2Var.T(1);
                    arrayList.add(new v0.b().g0(str).X(strC).H(i).V(z ? ky.b((bF & 64) != 0) : null).G());
                }
            }
            cq2Var.S(iF2);
        }
        return arrayList;
    }

    private boolean f(int i) {
        return (i & this.f2489a) != 0;
    }

    @Override // c14.c
    public SparseArray<c14> a() {
        return new SparseArray<>();
    }

    @Override // c14.c
    @Nullable
    public c14 b(int i, c14.b bVar) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new tt2(new mc2(bVar.f2370b));
            }
            if (i == 21) {
                return new tt2(new kh1());
            }
            if (i == 27) {
                if (f(4)) {
                    return null;
                }
                return new tt2(new xb1(c(bVar), f(1), f(8)));
            }
            if (i == 36) {
                return new tt2(new yb1(c(bVar)));
            }
            if (i == 89) {
                return new tt2(new ym0(bVar.f2371c));
            }
            if (i != 138) {
                if (i == 172) {
                    return new tt2(new x0(bVar.f2370b));
                }
                if (i == 257) {
                    return new pd3(new hq2("application/vnd.dvb.ait"));
                }
                if (i == 134) {
                    if (f(16)) {
                        return null;
                    }
                    return new pd3(new hq2("application/x-scte35"));
                }
                if (i != 135) {
                    switch (i) {
                        case 15:
                            if (!f(2)) {
                                break;
                            }
                            break;
                        case 16:
                            break;
                        case 17:
                            if (!f(2)) {
                                break;
                            }
                            break;
                        default:
                            switch (i) {
                                case 130:
                                    if (!f(64)) {
                                    }
                                    break;
                            }
                            break;
                    }
                    return null;
                }
                return new tt2(new t0(bVar.f2370b));
            }
            return new tt2(new lm0(bVar.f2370b));
        }
        return new tt2(new vb1(d(bVar)));
    }

    public ch0(int i, List<v0> list) {
        this.f2489a = i;
        this.f2490b = list;
    }
}
