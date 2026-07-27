package defpackage;

import android.content.Context;
import com.facebook.common.memory.PooledByteBuffer;
import defpackage.uj1;
import defpackage.zc4;

/* JADX INFO: loaded from: classes3.dex */
public class vj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f27130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zc4 f27132c;
    private final boolean d;
    private final boolean e;
    private final int f;
    private final int g;
    private boolean h;
    private final int i;
    private final boolean j;
    private final boolean k;
    private final d l;
    private final er3<Boolean> m;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final uj1.b f27133a;
        private zc4 d;
        private d m;
        public er3<Boolean> n;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f27134b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f27135c = false;
        private boolean e = false;
        private boolean f = false;
        private int g = 0;
        private int h = 0;
        public boolean i = false;
        private int j = 2048;
        private boolean k = false;
        private boolean l = false;

        public b(uj1.b bVar) {
            this.f27133a = bVar;
        }

        static /* synthetic */ zc4.a b(b bVar) {
            bVar.getClass();
            return null;
        }

        public vj1 m() {
            return new vj1(this);
        }
    }

    public static class c implements d {
        @Override // vj1.d
        public e13 a(Context context, wq wqVar, ni1 ni1Var, t13 t13Var, boolean z, boolean z2, boolean z3, zq0 zq0Var, dy2 dy2Var, t62<xr, vx> t62Var, t62<xr, PooledByteBuffer> t62Var2, eq eqVar, eq eqVar2, bs bsVar, rw2 rw2Var, int i, int i2, boolean z4, int i3) {
            return new e13(context, wqVar, ni1Var, t13Var, z, z2, z3, zq0Var, dy2Var, t62Var, t62Var2, eqVar, eqVar2, bsVar, rw2Var, i, i2, z4, i3);
        }
    }

    public interface d {
        e13 a(Context context, wq wqVar, ni1 ni1Var, t13 t13Var, boolean z, boolean z2, boolean z3, zq0 zq0Var, dy2 dy2Var, t62<xr, vx> t62Var, t62<xr, PooledByteBuffer> t62Var2, eq eqVar, eq eqVar2, bs bsVar, rw2 rw2Var, int i, int i2, boolean z4, int i3);
    }

    public boolean a() {
        return this.h;
    }

    public int b() {
        return this.g;
    }

    public int c() {
        return this.f;
    }

    public int d() {
        return this.i;
    }

    public d e() {
        return this.l;
    }

    public boolean f() {
        return this.e;
    }

    public boolean g() {
        return this.d;
    }

    public zc4 h() {
        return this.f27132c;
    }

    public zc4.a i() {
        return null;
    }

    public boolean j() {
        return this.f27131b;
    }

    public er3<Boolean> k() {
        return this.m;
    }

    public boolean l() {
        return this.j;
    }

    public boolean m() {
        return this.k;
    }

    public boolean n() {
        return this.f27130a;
    }

    private vj1(b bVar) {
        this.f27130a = bVar.f27134b;
        b.b(bVar);
        this.f27131b = bVar.f27135c;
        this.f27132c = bVar.d;
        this.d = bVar.e;
        this.e = bVar.f;
        this.f = bVar.g;
        this.g = bVar.h;
        this.h = bVar.i;
        this.i = bVar.j;
        this.j = bVar.k;
        this.k = bVar.l;
        if (bVar.m == null) {
            this.l = new c();
        } else {
            this.l = bVar.m;
        }
        this.m = bVar.n;
    }
}
