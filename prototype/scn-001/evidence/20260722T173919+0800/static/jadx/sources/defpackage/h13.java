package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class h13 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f21721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e13 f21722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ie2 f21723c;
    private final boolean d;
    private final boolean e;
    private final boolean f;
    private final qw3 g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final fk1 k;
    b13<yx<vx>> l;
    private b13<io0> m;
    b13<yx<vx>> n;
    b13<yx<vx>> o;
    b13<yx<vx>> p;
    b13<yx<vx>> q;
    b13<yx<vx>> r;
    b13<yx<vx>> s;
    b13<yx<vx>> t;
    Map<b13<yx<vx>>, b13<yx<vx>>> u = new HashMap();
    Map<b13<yx<vx>>, b13<Void>> v = new HashMap();
    Map<b13<yx<vx>>, b13<yx<vx>>> w = new HashMap();

    public h13(ContentResolver contentResolver, e13 e13Var, ie2 ie2Var, boolean z, boolean z2, qw3 qw3Var, boolean z3, boolean z4, boolean z5, boolean z6, fk1 fk1Var) {
        this.f21721a = contentResolver;
        this.f21722b = e13Var;
        this.f21723c = ie2Var;
        this.d = z;
        this.e = z2;
        this.g = qw3Var;
        this.h = z3;
        this.i = z4;
        this.f = z5;
        this.j = z6;
        this.k = fk1Var;
    }

    private b13<yx<vx>> a(ImageRequest imageRequest) {
        try {
            if (z21.d()) {
                z21.a("ProducerSequenceFactory#getBasicDecodedImageSequence");
            }
            kz2.g(imageRequest);
            Uri uriO = imageRequest.o();
            kz2.h(uriO, "Uri is null.");
            int iP = imageRequest.p();
            if (iP == 0) {
                b13<yx<vx>> b13VarK = k();
                if (z21.d()) {
                    z21.b();
                }
                return b13VarK;
            }
            switch (iP) {
                case 2:
                    b13<yx<vx>> b13VarJ = j();
                    if (z21.d()) {
                        z21.b();
                    }
                    return b13VarJ;
                case 3:
                    b13<yx<vx>> b13VarH = h();
                    if (z21.d()) {
                        z21.b();
                    }
                    return b13VarH;
                case 4:
                    if (r62.c(this.f21721a.getType(uriO))) {
                        b13<yx<vx>> b13VarJ2 = j();
                        if (z21.d()) {
                            z21.b();
                        }
                        return b13VarJ2;
                    }
                    b13<yx<vx>> b13VarG = g();
                    if (z21.d()) {
                        z21.b();
                    }
                    return b13VarG;
                case 5:
                    b13<yx<vx>> b13VarF = f();
                    if (z21.d()) {
                        z21.b();
                    }
                    return b13VarF;
                case 6:
                    b13<yx<vx>> b13VarI = i();
                    if (z21.d()) {
                        z21.b();
                    }
                    return b13VarI;
                case 7:
                    b13<yx<vx>> b13VarD = d();
                    if (z21.d()) {
                        z21.b();
                    }
                    return b13VarD;
                case 8:
                    return m();
                default:
                    throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + n(uriO));
            }
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    private synchronized b13<yx<vx>> b(b13<yx<vx>> b13Var) {
        b13<yx<vx>> b13VarF;
        b13VarF = this.w.get(b13Var);
        if (b13VarF == null) {
            b13VarF = this.f21722b.f(b13Var);
            this.w.put(b13Var, b13VarF);
        }
        return b13VarF;
    }

    private synchronized b13<io0> c() {
        if (z21.d()) {
            z21.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence");
        }
        if (this.m == null) {
            if (z21.d()) {
                z21.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence:init");
            }
            g5 g5VarA = e13.a(t(this.f21722b.u(this.f21723c)));
            this.m = g5VarA;
            this.m = this.f21722b.z(g5VarA, this.d && !this.h, this.k);
            if (z21.d()) {
                z21.b();
            }
        }
        if (z21.d()) {
            z21.b();
        }
        return this.m;
    }

    private synchronized b13<yx<vx>> d() {
        if (this.s == null) {
            b13<io0> b13VarH = this.f21722b.h();
            if (ad4.f1247a && (!this.e || ad4.d == null)) {
                b13VarH = this.f21722b.C(b13VarH);
            }
            this.s = p(this.f21722b.z(e13.a(b13VarH), true, this.k));
        }
        return this.s;
    }

    private synchronized b13<yx<vx>> f() {
        if (this.r == null) {
            this.r = q(this.f21722b.n());
        }
        return this.r;
    }

    private synchronized b13<yx<vx>> g() {
        if (this.p == null) {
            this.p = r(this.f21722b.o(), new fx3[]{this.f21722b.p(), this.f21722b.q()});
        }
        return this.p;
    }

    private synchronized b13<yx<vx>> h() {
        if (this.n == null) {
            this.n = q(this.f21722b.r());
        }
        return this.n;
    }

    private synchronized b13<yx<vx>> i() {
        if (this.q == null) {
            this.q = q(this.f21722b.s());
        }
        return this.q;
    }

    private synchronized b13<yx<vx>> j() {
        if (this.o == null) {
            this.o = o(this.f21722b.t());
        }
        return this.o;
    }

    private synchronized b13<yx<vx>> k() {
        if (z21.d()) {
            z21.a("ProducerSequenceFactory#getNetworkFetchSequence");
        }
        if (this.l == null) {
            if (z21.d()) {
                z21.a("ProducerSequenceFactory#getNetworkFetchSequence:init");
            }
            this.l = p(c());
            if (z21.d()) {
                z21.b();
            }
        }
        if (z21.d()) {
            z21.b();
        }
        return this.l;
    }

    private synchronized b13<yx<vx>> l(b13<yx<vx>> b13Var) {
        if (!this.u.containsKey(b13Var)) {
            this.u.put(b13Var, this.f21722b.w(this.f21722b.x(b13Var)));
        }
        return this.u.get(b13Var);
    }

    private synchronized b13<yx<vx>> m() {
        if (this.t == null) {
            this.t = q(this.f21722b.y());
        }
        return this.t;
    }

    private static String n(Uri uri) {
        String strValueOf = String.valueOf(uri);
        if (strValueOf.length() <= 30) {
            return strValueOf;
        }
        return strValueOf.substring(0, 30) + "...";
    }

    private b13<yx<vx>> o(b13<yx<vx>> b13Var) {
        return this.f21722b.c(this.f21722b.b(this.f21722b.d(this.f21722b.e(b13Var)), this.g));
    }

    private b13<yx<vx>> p(b13<io0> b13Var) {
        if (z21.d()) {
            z21.a("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        }
        b13<yx<vx>> b13VarO = o(this.f21722b.i(b13Var));
        if (z21.d()) {
            z21.b();
        }
        return b13VarO;
    }

    private b13<yx<vx>> q(b13<io0> b13Var) {
        return r(b13Var, new fx3[]{this.f21722b.q()});
    }

    private b13<yx<vx>> r(b13<io0> b13Var, fx3<io0>[] fx3VarArr) {
        return p(v(t(b13Var), fx3VarArr));
    }

    private b13<io0> s(b13<io0> b13Var) {
        si0 si0VarK;
        if (z21.d()) {
            z21.a("ProducerSequenceFactory#newDiskCacheSequence");
        }
        if (this.f) {
            si0VarK = this.f21722b.k(this.f21722b.v(b13Var));
        } else {
            si0VarK = this.f21722b.k(b13Var);
        }
        pi0 pi0VarJ = this.f21722b.j(si0VarK);
        if (z21.d()) {
            z21.b();
        }
        return pi0VarJ;
    }

    private b13<io0> t(b13<io0> b13Var) {
        if (ad4.f1247a && (!this.e || ad4.d == null)) {
            b13Var = this.f21722b.C(b13Var);
        }
        if (this.j) {
            b13Var = s(b13Var);
        }
        return this.f21722b.l(this.f21722b.m(b13Var));
    }

    private b13<io0> u(fx3<io0>[] fx3VarArr) {
        return this.f21722b.z(this.f21722b.B(fx3VarArr), true, this.k);
    }

    private b13<io0> v(b13<io0> b13Var, fx3<io0>[] fx3VarArr) {
        return e13.g(u(fx3VarArr), this.f21722b.A(this.f21722b.z(e13.a(b13Var), true, this.k)));
    }

    public b13<yx<vx>> e(ImageRequest imageRequest) {
        if (z21.d()) {
            z21.a("ProducerSequenceFactory#getDecodedImageProducerSequence");
        }
        b13<yx<vx>> b13VarA = a(imageRequest);
        if (imageRequest.f() != null) {
            b13VarA = l(b13VarA);
        }
        if (this.i) {
            b13VarA = b(b13VarA);
        }
        if (z21.d()) {
            z21.b();
        }
        return b13VarA;
    }
}
