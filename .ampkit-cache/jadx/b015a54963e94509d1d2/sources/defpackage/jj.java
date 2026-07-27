package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.v0;
import defpackage.sd3;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class jj implements ns0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23094c;
    private kj e;
    private long h;

    @Nullable
    private uw i;
    private int m;
    private boolean n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cq2 f23092a = new cq2(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f23093b = new c();
    private ps0 d = new om0();
    private uw[] g = new uw[0];
    private long k = -1;
    private long l = -1;
    private int j = -1;
    private long f = -9223372036854775807L;

    private class b implements sd3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f23095a;

        public b(long j) {
            this.f23095a = j;
        }

        @Override // defpackage.sd3
        public sd3.a f(long j) {
            sd3.a aVarI = jj.this.g[0].i(j);
            for (int i = 1; i < jj.this.g.length; i++) {
                sd3.a aVarI2 = jj.this.g[i].i(j);
                if (aVarI2.f26159a.f26770b < aVarI.f26159a.f26770b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // defpackage.sd3
        public boolean h() {
            return true;
        }

        @Override // defpackage.sd3
        public long i() {
            return this.f23095a;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23099c;

        private c() {
        }

        public void a(cq2 cq2Var) {
            this.f23097a = cq2Var.s();
            this.f23098b = cq2Var.s();
            this.f23099c = 0;
        }

        public void b(cq2 cq2Var) throws ParserException {
            a(cq2Var);
            if (this.f23097a == 1414744396) {
                this.f23099c = cq2Var.s();
                return;
            }
            throw ParserException.createForMalformedContainer("LIST expected, found: " + this.f23097a, null);
        }
    }

    private static void f(os0 os0Var) throws IOException {
        if ((os0Var.getPosition() & 1) == 1) {
            os0Var.m(1);
        }
    }

    @Nullable
    private uw g(int i) {
        for (uw uwVar : this.g) {
            if (uwVar.j(i)) {
                return uwVar;
            }
        }
        return null;
    }

    private void h(cq2 cq2Var) throws IOException {
        bv1 bv1VarC = bv1.c(1819436136, cq2Var);
        if (bv1VarC.getType() != 1819436136) {
            throw ParserException.createForMalformedContainer("Unexpected header list type " + bv1VarC.getType(), null);
        }
        kj kjVar = (kj) bv1VarC.b(kj.class);
        if (kjVar == null) {
            throw ParserException.createForMalformedContainer("AviHeader not found", null);
        }
        this.e = kjVar;
        this.f = ((long) kjVar.f23381c) * ((long) kjVar.f23379a);
        ArrayList arrayList = new ArrayList();
        r34<ij> it = bv1VarC.f2272a.iterator();
        int i = 0;
        while (it.hasNext()) {
            ij next = it.next();
            if (next.getType() == 1819440243) {
                int i2 = i + 1;
                uw uwVarK = k((bv1) next, i);
                if (uwVarK != null) {
                    arrayList.add(uwVarK);
                }
                i = i2;
            }
        }
        this.g = (uw[]) arrayList.toArray(new uw[0]);
        this.d.s();
    }

    private void i(cq2 cq2Var) {
        long j = j(cq2Var);
        while (cq2Var.a() >= 16) {
            int iS = cq2Var.s();
            int iS2 = cq2Var.s();
            long jS = ((long) cq2Var.s()) + j;
            cq2Var.s();
            uw uwVarG = g(iS);
            if (uwVarG != null) {
                if ((iS2 & 16) == 16) {
                    uwVarG.b(jS);
                }
                uwVarG.k();
            }
        }
        for (uw uwVar : this.g) {
            uwVar.c();
        }
        this.n = true;
        this.d.p(new b(this.f));
    }

    private long j(cq2 cq2Var) {
        if (cq2Var.a() < 16) {
            return 0L;
        }
        int iF = cq2Var.f();
        cq2Var.T(8);
        long jS = cq2Var.s();
        long j = this.k;
        long j2 = jS <= j ? j + 8 : 0L;
        cq2Var.S(iF);
        return j2;
    }

    @Nullable
    private uw k(bv1 bv1Var, int i) {
        lj ljVar = (lj) bv1Var.b(lj.class);
        sp3 sp3Var = (sp3) bv1Var.b(sp3.class);
        if (ljVar == null) {
            yy1.i("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (sp3Var == null) {
            yy1.i("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jA = ljVar.a();
        v0 v0Var = sp3Var.f26285a;
        v0.b bVarB = v0Var.b();
        bVarB.T(i);
        int i2 = ljVar.f;
        if (i2 != 0) {
            bVarB.Y(i2);
        }
        yp3 yp3Var = (yp3) bv1Var.b(yp3.class);
        if (yp3Var != null) {
            bVarB.W(yp3Var.f28482a);
        }
        int iK = eb2.k(v0Var.l);
        if (iK != 1 && iK != 2) {
            return null;
        }
        cz3 cz3VarF = this.d.f(i, iK);
        cz3VarF.d(bVarB.G());
        uw uwVar = new uw(i, iK, jA, ljVar.e, cz3VarF);
        this.f = jA;
        return uwVar;
    }

    private int l(os0 os0Var) throws IOException {
        if (os0Var.getPosition() >= this.l) {
            return -1;
        }
        uw uwVar = this.i;
        if (uwVar == null) {
            f(os0Var);
            os0Var.o(this.f23092a.e(), 0, 12);
            this.f23092a.S(0);
            int iS = this.f23092a.s();
            if (iS == 1414744396) {
                this.f23092a.S(8);
                os0Var.m(this.f23092a.s() != 1769369453 ? 8 : 12);
                os0Var.e();
                return 0;
            }
            int iS2 = this.f23092a.s();
            if (iS == 1263424842) {
                this.h = os0Var.getPosition() + ((long) iS2) + 8;
                return 0;
            }
            os0Var.m(8);
            os0Var.e();
            uw uwVarG = g(iS);
            if (uwVarG == null) {
                this.h = os0Var.getPosition() + ((long) iS2);
                return 0;
            }
            uwVarG.n(iS2);
            this.i = uwVarG;
        } else if (uwVar.m(os0Var)) {
            this.i = null;
        }
        return 0;
    }

    private boolean m(os0 os0Var, my2 my2Var) throws IOException {
        boolean z;
        if (this.h != -1) {
            long position = os0Var.getPosition();
            long j = this.h;
            if (j < position || j > PlaybackStateCompat.ACTION_SET_REPEAT_MODE + position) {
                my2Var.f24436a = j;
                z = true;
            } else {
                os0Var.m((int) (j - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.h = -1L;
        return z;
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        this.h = -1L;
        this.i = null;
        for (uw uwVar : this.g) {
            uwVar.o(j);
        }
        if (j != 0) {
            this.f23094c = 6;
        } else if (this.g.length == 0) {
            this.f23094c = 0;
        } else {
            this.f23094c = 3;
        }
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        this.f23094c = 0;
        this.d = ps0Var;
        this.h = -1L;
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException {
        if (m(os0Var, my2Var)) {
            return 1;
        }
        switch (this.f23094c) {
            case 0:
                if (!e(os0Var)) {
                    throw ParserException.createForMalformedContainer("AVI Header List not found", null);
                }
                os0Var.m(12);
                this.f23094c = 1;
                return 0;
            case 1:
                os0Var.readFully(this.f23092a.e(), 0, 12);
                this.f23092a.S(0);
                this.f23093b.b(this.f23092a);
                c cVar = this.f23093b;
                if (cVar.f23099c == 1819436136) {
                    this.j = cVar.f23098b;
                    this.f23094c = 2;
                    return 0;
                }
                throw ParserException.createForMalformedContainer("hdrl expected, found: " + this.f23093b.f23099c, null);
            case 2:
                int i = this.j - 4;
                cq2 cq2Var = new cq2(i);
                os0Var.readFully(cq2Var.e(), 0, i);
                h(cq2Var);
                this.f23094c = 3;
                return 0;
            case 3:
                if (this.k != -1) {
                    long position = os0Var.getPosition();
                    long j = this.k;
                    if (position != j) {
                        this.h = j;
                        return 0;
                    }
                }
                os0Var.o(this.f23092a.e(), 0, 12);
                os0Var.e();
                this.f23092a.S(0);
                this.f23093b.a(this.f23092a);
                int iS = this.f23092a.s();
                int i2 = this.f23093b.f23097a;
                if (i2 == 1179011410) {
                    os0Var.m(12);
                    return 0;
                }
                if (i2 != 1414744396 || iS != 1769369453) {
                    this.h = os0Var.getPosition() + ((long) this.f23093b.f23098b) + 8;
                    return 0;
                }
                long position2 = os0Var.getPosition();
                this.k = position2;
                this.l = position2 + ((long) this.f23093b.f23098b) + 8;
                if (!this.n) {
                    if (((kj) mf.e(this.e)).a()) {
                        this.f23094c = 4;
                        this.h = this.l;
                        return 0;
                    }
                    this.d.p(new sd3.b(this.f));
                    this.n = true;
                }
                this.h = os0Var.getPosition() + 12;
                this.f23094c = 6;
                return 0;
            case 4:
                os0Var.readFully(this.f23092a.e(), 0, 8);
                this.f23092a.S(0);
                int iS2 = this.f23092a.s();
                int iS3 = this.f23092a.s();
                if (iS2 == 829973609) {
                    this.f23094c = 5;
                    this.m = iS3;
                } else {
                    this.h = os0Var.getPosition() + ((long) iS3);
                }
                return 0;
            case 5:
                cq2 cq2Var2 = new cq2(this.m);
                os0Var.readFully(cq2Var2.e(), 0, this.m);
                i(cq2Var2);
                this.f23094c = 6;
                this.h = this.k;
                return 0;
            case 6:
                return l(os0Var);
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        os0Var.o(this.f23092a.e(), 0, 12);
        this.f23092a.S(0);
        if (this.f23092a.s() != 1179011410) {
            return false;
        }
        this.f23092a.T(4);
        return this.f23092a.s() == 541677121;
    }

    @Override // defpackage.ns0
    public void release() {
    }
}
