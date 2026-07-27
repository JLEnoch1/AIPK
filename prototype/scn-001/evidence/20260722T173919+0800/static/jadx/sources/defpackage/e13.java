package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.producers.a;
import com.facebook.imagepipeline.producers.b;

/* JADX INFO: loaded from: classes3.dex */
public class e13 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ContentResolver f20347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Resources f20348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager f20349c;
    private final wq d;
    private final ni1 e;
    private final t13 f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final zq0 j;
    private final dy2 k;
    private final eq l;
    private final eq m;
    private final t62<xr, PooledByteBuffer> n;
    private final t62<xr, vx> o;
    private final bs p;
    private final rw2 q;
    private final int r;
    private final int s;
    private boolean t;
    private final int u;

    public e13(Context context, wq wqVar, ni1 ni1Var, t13 t13Var, boolean z, boolean z2, boolean z3, zq0 zq0Var, dy2 dy2Var, t62<xr, vx> t62Var, t62<xr, PooledByteBuffer> t62Var2, eq eqVar, eq eqVar2, bs bsVar, rw2 rw2Var, int i, int i2, boolean z4, int i3) {
        this.f20347a = context.getApplicationContext().getContentResolver();
        this.f20348b = context.getApplicationContext().getResources();
        this.f20349c = context.getApplicationContext().getAssets();
        this.d = wqVar;
        this.e = ni1Var;
        this.f = t13Var;
        this.g = z;
        this.h = z2;
        this.i = z3;
        this.j = zq0Var;
        this.k = dy2Var;
        this.o = t62Var;
        this.n = t62Var2;
        this.l = eqVar;
        this.m = eqVar2;
        this.p = bsVar;
        this.q = rw2Var;
        this.r = i;
        this.s = i2;
        this.t = z4;
        this.u = i3;
    }

    public static g5 a(b13<io0> b13Var) {
        return new g5(b13Var);
    }

    public static sp g(b13<io0> b13Var, b13<io0> b13Var2) {
        return new sp(b13Var, b13Var2);
    }

    public <T> xw3<T> A(b13<T> b13Var) {
        return new xw3<>(5, this.j.a(), b13Var);
    }

    public ex3 B(fx3<io0>[] fx3VarArr) {
        return new ex3(fx3VarArr);
    }

    public bd4 C(b13<io0> b13Var) {
        return new bd4(this.j.d(), this.k, b13Var);
    }

    public <T> pw3<T> b(b13<T> b13Var, qw3 qw3Var) {
        return new pw3<>(b13Var, qw3Var);
    }

    public tn c(b13<yx<vx>> b13Var) {
        return new tn(this.o, this.p, b13Var);
    }

    public vn d(b13<yx<vx>> b13Var) {
        return new vn(this.p, b13Var);
    }

    public wn e(b13<yx<vx>> b13Var) {
        return new wn(this.o, this.p, b13Var);
    }

    public co f(b13<yx<vx>> b13Var) {
        return new co(b13Var, this.r, this.s, this.t);
    }

    public p70 h() {
        return new p70(this.k);
    }

    public a i(b13<io0> b13Var) {
        return new a(this.d, this.j.c(), this.e, this.f, this.g, this.h, this.i, b13Var, this.u);
    }

    public pi0 j(b13<io0> b13Var) {
        return new pi0(this.l, this.m, this.p, b13Var);
    }

    public si0 k(b13<io0> b13Var) {
        return new si0(this.l, this.m, this.p, b13Var);
    }

    public fo0 l(b13<io0> b13Var) {
        return new fo0(this.p, b13Var);
    }

    public ko0 m(b13<io0> b13Var) {
        return new ko0(this.n, this.p, b13Var);
    }

    public wv1 n() {
        return new wv1(this.j.e(), this.k, this.f20349c);
    }

    public yv1 o() {
        return new yv1(this.j.e(), this.k, this.f20347a);
    }

    public zv1 p() {
        return new zv1(this.j.e(), this.k, this.f20347a);
    }

    public bw1 q() {
        return new bw1(this.j.e(), this.k, this.f20347a);
    }

    public dw1 r() {
        return new dw1(this.j.e(), this.k);
    }

    public lw1 s() {
        return new lw1(this.j.e(), this.k, this.f20348b);
    }

    public ow1 t() {
        return new ow1(this.j.e(), this.f20347a);
    }

    public he2 u(ie2 ie2Var) {
        return new he2(this.k, this.d, ie2Var);
    }

    public gq2 v(b13<io0> b13Var) {
        return new gq2(this.l, this.p, this.k, this.d, b13Var);
    }

    public ny2 w(b13<yx<vx>> b13Var) {
        return new ny2(this.o, this.p, b13Var);
    }

    public py2 x(b13<yx<vx>> b13Var) {
        return new py2(b13Var, this.q, this.j.d());
    }

    public a33 y() {
        return new a33(this.j.e(), this.k, this.f20347a);
    }

    public b z(b13<io0> b13Var, boolean z, fk1 fk1Var) {
        return new b(this.j.d(), this.k, b13Var, z, fk1Var);
    }
}
