package defpackage;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import defpackage.cz3;
import defpackage.rw;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class rq implements ps0, rw {
    public static final rw.a j = new rw.a() { // from class: qq
        @Override // rw.a
        public final rw a(int i, v0 v0Var, boolean z, List list, cz3 cz3Var, qx2 qx2Var) {
            return rq.g(i, v0Var, z, list, cz3Var, qx2Var);
        }
    };
    private static final my2 k = new my2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ns0 f25981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v0 f25983c;
    private final SparseArray<a> d = new SparseArray<>();
    private boolean e;

    @Nullable
    private rw.b f;
    private long g;
    private sd3 h;
    private v0[] i;

    private static final class a implements cz3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f25985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private final v0 f25986c;
        private final pm0 d = new pm0();
        public v0 e;
        private cz3 f;
        private long g;

        public a(int i, int i2, @Nullable v0 v0Var) {
            this.f25984a = i;
            this.f25985b = i2;
            this.f25986c = v0Var;
        }

        @Override // defpackage.cz3
        public /* synthetic */ void a(cq2 cq2Var, int i) {
            bz3.b(this, cq2Var, i);
        }

        @Override // defpackage.cz3
        public void b(long j, int i, int i2, int i3, @Nullable cz3.a aVar) {
            long j2 = this.g;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f = this.d;
            }
            ((cz3) p54.j(this.f)).b(j, i, i2, i3, aVar);
        }

        @Override // defpackage.cz3
        public void c(cq2 cq2Var, int i, int i2) {
            ((cz3) p54.j(this.f)).a(cq2Var, i);
        }

        @Override // defpackage.cz3
        public void d(v0 v0Var) {
            v0 v0Var2 = this.f25986c;
            if (v0Var2 != null) {
                v0Var = v0Var.k(v0Var2);
            }
            this.e = v0Var;
            ((cz3) p54.j(this.f)).d(this.e);
        }

        @Override // defpackage.cz3
        public /* synthetic */ int e(t70 t70Var, int i, boolean z) {
            return bz3.a(this, t70Var, i, z);
        }

        @Override // defpackage.cz3
        public int f(t70 t70Var, int i, boolean z, int i2) throws IOException {
            return ((cz3) p54.j(this.f)).e(t70Var, i, z);
        }

        public void g(@Nullable rw.b bVar, long j) {
            if (bVar == null) {
                this.f = this.d;
                return;
            }
            this.g = j;
            cz3 cz3VarF = bVar.f(this.f25984a, this.f25985b);
            this.f = cz3VarF;
            v0 v0Var = this.e;
            if (v0Var != null) {
                cz3VarF.d(v0Var);
            }
        }
    }

    public rq(ns0 ns0Var, int i, v0 v0Var) {
        this.f25981a = ns0Var;
        this.f25982b = i;
        this.f25983c = v0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rw g(int i, v0 v0Var, boolean z, List list, cz3 cz3Var, qx2 qx2Var) {
        ns0 k21Var;
        String str = v0Var.k;
        if (eb2.r(str)) {
            return null;
        }
        if (eb2.q(str)) {
            k21Var = new u12(1);
        } else {
            k21Var = new k21(z ? 4 : 0, null, null, list, cz3Var);
        }
        return new rq(k21Var, i, v0Var);
    }

    @Override // defpackage.rw
    public boolean a(os0 os0Var) throws IOException {
        int iD = this.f25981a.d(os0Var, k);
        mf.g(iD != 1);
        return iD == 0;
    }

    @Override // defpackage.rw
    public void b(@Nullable rw.b bVar, long j2, long j3) {
        this.f = bVar;
        this.g = j3;
        if (!this.e) {
            this.f25981a.c(this);
            if (j2 != -9223372036854775807L) {
                this.f25981a.a(0L, j2);
            }
            this.e = true;
            return;
        }
        ns0 ns0Var = this.f25981a;
        if (j2 == -9223372036854775807L) {
            j2 = 0;
        }
        ns0Var.a(0L, j2);
        for (int i = 0; i < this.d.size(); i++) {
            this.d.valueAt(i).g(bVar, j3);
        }
    }

    @Override // defpackage.rw
    @Nullable
    public tw c() {
        sd3 sd3Var = this.h;
        if (sd3Var instanceof tw) {
            return (tw) sd3Var;
        }
        return null;
    }

    @Override // defpackage.rw
    @Nullable
    public v0[] d() {
        return this.i;
    }

    @Override // defpackage.ps0
    public cz3 f(int i, int i2) {
        a aVar = this.d.get(i);
        if (aVar == null) {
            mf.g(this.i == null);
            aVar = new a(i, i2, i2 == this.f25982b ? this.f25983c : null);
            aVar.g(this.f, this.g);
            this.d.put(i, aVar);
        }
        return aVar;
    }

    @Override // defpackage.ps0
    public void p(sd3 sd3Var) {
        this.h = sd3Var;
    }

    @Override // defpackage.rw
    public void release() {
        this.f25981a.release();
    }

    @Override // defpackage.ps0
    public void s() {
        v0[] v0VarArr = new v0[this.d.size()];
        for (int i = 0; i < this.d.size(); i++) {
            v0VarArr[i] = (v0) mf.i(this.d.valueAt(i).e);
        }
        this.i = v0VarArr;
    }
}
