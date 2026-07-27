package t1;

import com.google.android.exoplayer2.util.k0;
import com.google.android.exoplayer2.util.x;
import com.google.android.exoplayer2.util.y;
import java.nio.ByteBuffer;
import n1.a;
import n1.h;

/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f13612a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f13613b = new x();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k0 f13614c;

    @Override // n1.h
    protected n1.a b(n1.e eVar, ByteBuffer byteBuffer) {
        k0 k0Var = this.f13614c;
        if (k0Var == null || eVar.f12397h != k0Var.e()) {
            k0 k0Var2 = new k0(eVar.f3730d);
            this.f13614c = k0Var2;
            k0Var2.a(eVar.f3730d - eVar.f12397h);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f13612a.K(bArrArray, iLimit);
        this.f13613b.o(bArrArray, iLimit);
        this.f13613b.r(39);
        long jH = (((long) this.f13613b.h(1)) << 32) | ((long) this.f13613b.h(32));
        this.f13613b.r(20);
        int iH = this.f13613b.h(12);
        int iH2 = this.f13613b.h(8);
        this.f13612a.N(14);
        a.b bVarE = iH2 != 0 ? iH2 != 255 ? iH2 != 4 ? iH2 != 5 ? iH2 != 6 ? null : g.e(this.f13612a, jH, this.f13614c) : d.e(this.f13612a, jH, this.f13614c) : f.e(this.f13612a) : a.e(this.f13612a, iH, jH) : new e();
        return bVarE == null ? new n1.a(new a.b[0]) : new n1.a(bVarE);
    }
}
