package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import defpackage.j50;
import defpackage.vj1;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class uj1 {
    private static c B = new c(null);
    private final boolean A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.Config f26806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er3<u62> f26807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j50.c f26808c;
    private final bs d;
    private final Context e;
    private final boolean f;
    private final jv0 g;
    private final er3<u62> h;
    private final zq0 i;
    private final uh1 j;

    @Nullable
    private final ni1 k;

    @Nullable
    private final fk1 l;

    @Nullable
    private final Integer m;
    private final er3<Boolean> n;
    private final oi0 o;
    private final c72 p;
    private final int q;
    private final ie2 r;
    private final int s;

    @Nullable
    private final rw2 t;
    private final yx2 u;
    private final t13 v;
    private final Set<s63> w;
    private final boolean x;
    private final oi0 y;
    private final vj1 z;

    class a implements er3<Boolean> {
        a() {
        }

        @Override // defpackage.er3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.TRUE;
        }
    }

    public static class b {
        private boolean A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Bitmap.Config f26810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private er3<u62> f26811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private j50.c f26812c;
        private bs d;
        private final Context e;
        private boolean f;
        private er3<u62> g;
        private zq0 h;
        private uh1 i;
        private ni1 j;
        private fk1 k;

        @Nullable
        private Integer l;
        private er3<Boolean> m;
        private oi0 n;
        private c72 o;

        @Nullable
        private Integer p;
        private ie2 q;
        private rw2 r;
        private yx2 s;
        private t13 t;
        private Set<s63> u;
        private boolean v;
        private oi0 w;
        private jv0 x;
        private int y;
        private final vj1.b z;

        /* synthetic */ b(Context context, a aVar) {
            this(context);
        }

        static /* synthetic */ oi1 q(b bVar) {
            bVar.getClass();
            return null;
        }

        public uj1 C() {
            return new uj1(this, null);
        }

        private b(Context context) {
            this.f = false;
            this.l = null;
            this.p = null;
            this.v = true;
            this.y = -1;
            this.z = new vj1.b(this);
            this.A = true;
            this.e = (Context) kz2.g(context);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f26813a;

        /* synthetic */ c(a aVar) {
            this();
        }

        public boolean a() {
            return this.f26813a;
        }

        private c() {
            this.f26813a = false;
        }
    }

    /* synthetic */ uj1(b bVar, a aVar) {
        this(bVar);
    }

    public static b D(Context context) {
        return new b(context, null);
    }

    private static void E(zc4 zc4Var, vj1 vj1Var, jn jnVar) {
        ad4.d = zc4Var;
        vj1Var.i();
        if (jnVar != null) {
            zc4Var.a(jnVar);
        }
    }

    public static c e() {
        return B;
    }

    private static oi0 f(Context context) {
        try {
            if (z21.d()) {
                z21.a("DiskCacheConfig.getDefaultMainDiskCacheConfig");
            }
            return oi0.l(context).m();
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    @Nullable
    private static fk1 o(b bVar) {
        if (bVar.k != null && bVar.l != null) {
            throw new IllegalStateException("You can't define a custom ImageTranscoderFactory and provide an ImageTranscoderType");
        }
        if (bVar.k != null) {
            return bVar.k;
        }
        return null;
    }

    private static int t(b bVar, vj1 vj1Var) {
        return bVar.p != null ? bVar.p.intValue() : vj1Var.l() ? 1 : 0;
    }

    public boolean A() {
        return this.A;
    }

    public boolean B() {
        return this.f;
    }

    public boolean C() {
        return this.x;
    }

    public Bitmap.Config a() {
        return this.f26806a;
    }

    public er3<u62> b() {
        return this.f26807b;
    }

    public j50.c c() {
        return this.f26808c;
    }

    public bs d() {
        return this.d;
    }

    public er3<u62> g() {
        return this.h;
    }

    public Context getContext() {
        return this.e;
    }

    public zq0 h() {
        return this.i;
    }

    public vj1 i() {
        return this.z;
    }

    public jv0 j() {
        return this.g;
    }

    public uh1 k() {
        return this.j;
    }

    @Nullable
    public ni1 l() {
        return this.k;
    }

    @Nullable
    public oi1 m() {
        return null;
    }

    @Nullable
    public fk1 n() {
        return this.l;
    }

    @Nullable
    public Integer p() {
        return this.m;
    }

    public er3<Boolean> q() {
        return this.n;
    }

    public oi0 r() {
        return this.o;
    }

    public int s() {
        return this.q;
    }

    public c72 u() {
        return this.p;
    }

    public ie2 v() {
        return this.r;
    }

    public yx2 w() {
        return this.u;
    }

    public t13 x() {
        return this.v;
    }

    public Set<s63> y() {
        return Collections.unmodifiableSet(this.w);
    }

    public oi0 z() {
        return this.y;
    }

    private uj1(b bVar) {
        zc4 zc4VarI;
        if (z21.d()) {
            z21.a("ImagePipelineConfig()");
        }
        vj1 vj1VarM = bVar.z.m();
        this.z = vj1VarM;
        this.f26807b = bVar.f26811b == null ? new ud0((ActivityManager) bVar.e.getSystemService("activity")) : bVar.f26811b;
        this.f26808c = bVar.f26812c == null ? new xn() : bVar.f26812c;
        this.f26806a = bVar.f26810a == null ? Bitmap.Config.ARGB_8888 : bVar.f26810a;
        this.d = bVar.d == null ? xd0.f() : bVar.d;
        this.e = (Context) kz2.g(bVar.e);
        this.g = bVar.x == null ? new yi0(new zm0()) : bVar.x;
        this.f = bVar.f;
        this.h = bVar.g == null ? new qe0() : bVar.g;
        this.j = bVar.i == null ? ye2.n() : bVar.i;
        this.k = bVar.j;
        this.l = o(bVar);
        this.m = bVar.l;
        this.n = bVar.m == null ? new a() : bVar.m;
        oi0 oi0VarF = bVar.n == null ? f(bVar.e) : bVar.n;
        this.o = oi0VarF;
        this.p = bVar.o == null ? bf2.b() : bVar.o;
        this.q = t(bVar, vj1VarM);
        int i = bVar.y < 0 ? 30000 : bVar.y;
        this.s = i;
        if (z21.d()) {
            z21.a("ImagePipelineConfig->mNetworkFetcher");
        }
        this.r = bVar.q == null ? new ie1(i) : bVar.q;
        if (z21.d()) {
            z21.b();
        }
        this.t = bVar.r;
        yx2 yx2Var = bVar.s == null ? new yx2(xx2.l().l()) : bVar.s;
        this.u = yx2Var;
        this.v = bVar.t == null ? new yl3() : bVar.t;
        this.w = bVar.u == null ? new HashSet<>() : bVar.u;
        this.x = bVar.v;
        this.y = bVar.w != null ? bVar.w : oi0VarF;
        b.q(bVar);
        this.i = bVar.h == null ? new se0(yx2Var.d()) : bVar.h;
        this.A = bVar.A;
        zc4 zc4VarH = vj1VarM.h();
        if (zc4VarH != null) {
            E(zc4VarH, vj1VarM, new vd1(w()));
        } else if (vj1VarM.n() && ad4.f1247a && (zc4VarI = ad4.i()) != null) {
            E(zc4VarI, vj1VarM, new vd1(w()));
        }
        if (z21.d()) {
            z21.b();
        }
    }
}
