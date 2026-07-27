package l1;

import android.util.SparseArray;
import com.google.android.exoplayer2.s0;
import java.util.ArrayList;
import java.util.List;
import l1.i0;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class j implements i0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f11773b;

    public j(int i6) {
        this(i6, com.google.common.collect.y.of());
    }

    private d0 c(i0.b bVar) {
        return new d0(e(bVar));
    }

    private k0 d(i0.b bVar) {
        return new k0(e(bVar));
    }

    private List e(i0.b bVar) {
        String str;
        int i6;
        if (f(32)) {
            return this.f11773b;
        }
        com.google.android.exoplayer2.util.y yVar = new com.google.android.exoplayer2.util.y(bVar.f11766d);
        List arrayList = this.f11773b;
        while (yVar.a() > 0) {
            int iA = yVar.A();
            int iD = yVar.d() + yVar.A();
            if (iA == 134) {
                arrayList = new ArrayList();
                int iA2 = yVar.A() & 31;
                for (int i7 = 0; i7 < iA2; i7++) {
                    String strX = yVar.x(3);
                    int iA3 = yVar.A();
                    boolean z5 = (iA3 & 128) != 0;
                    if (z5) {
                        i6 = iA3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i6 = 1;
                    }
                    byte bA = (byte) yVar.A();
                    yVar.N(1);
                    arrayList.add(new s0.b().e0(str).V(strX).F(i6).T(z5 ? com.google.android.exoplayer2.util.d.b((bA & 64) != 0) : null).E());
                }
            }
            yVar.M(iD);
        }
        return arrayList;
    }

    private boolean f(int i6) {
        return (i6 & this.f11772a) != 0;
    }

    @Override // l1.i0.c
    public SparseArray a() {
        return new SparseArray();
    }

    @Override // l1.i0.c
    public i0 b(int i6, i0.b bVar) {
        if (i6 == 2) {
            return new w(new n(d(bVar)));
        }
        if (i6 == 3 || i6 == 4) {
            return new w(new t(bVar.f11764b));
        }
        if (i6 == 21) {
            return new w(new r());
        }
        if (i6 == 27) {
            if (f(4)) {
                return null;
            }
            return new w(new p(c(bVar), f(1), f(8)));
        }
        if (i6 == 36) {
            return new w(new q(c(bVar)));
        }
        if (i6 == 89) {
            return new w(new l(bVar.f11765c));
        }
        if (i6 != 138) {
            if (i6 == 172) {
                return new w(new f(bVar.f11764b));
            }
            if (i6 == 257) {
                return new c0(new v("application/vnd.dvb.ait"));
            }
            if (i6 != 129) {
                if (i6 != 130) {
                    if (i6 == 134) {
                        if (f(16)) {
                            return null;
                        }
                        return new c0(new v("application/x-scte35"));
                    }
                    if (i6 != 135) {
                        switch (i6) {
                            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                                if (f(2)) {
                                    return null;
                                }
                                return new w(new i(false, bVar.f11764b));
                            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                                return new w(new o(d(bVar)));
                            case 17:
                                if (f(2)) {
                                    return null;
                                }
                                return new w(new s(bVar.f11764b));
                            default:
                                return null;
                        }
                    }
                } else if (!f(64)) {
                    return null;
                }
            }
            return new w(new c(bVar.f11764b));
        }
        return new w(new k(bVar.f11764b));
    }

    public j(int i6, List list) {
        this.f11772a = i6;
        this.f11773b = list;
    }
}
