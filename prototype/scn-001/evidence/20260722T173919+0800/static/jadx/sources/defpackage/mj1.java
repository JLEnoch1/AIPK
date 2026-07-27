package defpackage;

import com.facebook.imagepipeline.request.ImageRequest;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class mj1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private String f24250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private String f24251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private ImageRequest f24252c;

    @Nullable
    private Object d;

    @Nullable
    private xi1 e;
    private boolean n;
    private long f = -1;
    private long g = -1;
    private long h = -1;
    private long i = -1;
    private long j = -1;
    private long k = -1;
    private long l = -1;
    private int m = -1;
    private int o = -1;
    private int p = -1;
    private int q = -1;
    private int r = -1;
    private long s = -1;
    private long t = -1;

    public int a() {
        return this.q;
    }

    public void b() {
        this.f24251b = null;
        this.f24252c = null;
        this.d = null;
        this.e = null;
        this.f = -1L;
        this.h = -1L;
        this.i = -1L;
        this.j = -1L;
        this.k = -1L;
        this.l = -1L;
        this.m = 1;
        this.n = false;
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = -1;
        this.s = -1L;
        this.t = -1L;
    }

    public void c(@Nullable Object obj) {
        this.d = obj;
    }

    public void d(long j) {
        this.j = j;
    }

    public void e(long j) {
        this.i = j;
    }

    public void f(long j) {
        this.h = j;
    }

    public void g(@Nullable String str) {
        this.f24250a = str;
    }

    public void h(long j) {
        this.g = j;
    }

    public void i(long j) {
        this.f = j;
    }

    public void j(@Nullable xi1 xi1Var) {
        this.e = xi1Var;
    }

    public void k(int i) {
        this.q = i;
    }

    public void l(int i) {
        this.m = i;
    }

    public void m(@Nullable ImageRequest imageRequest) {
        this.f24252c = imageRequest;
    }

    public void n(long j) {
        this.l = j;
    }

    public void o(long j) {
        this.k = j;
    }

    public void p(long j) {
        this.t = j;
    }

    public void q(int i) {
        this.p = i;
    }

    public void r(int i) {
        this.o = i;
    }

    public void s(boolean z) {
        this.n = z;
    }

    public void t(@Nullable String str) {
        this.f24251b = str;
    }

    public void u(long j) {
        this.s = j;
    }

    public void v(boolean z) {
        this.r = z ? 1 : 2;
    }

    public hj1 w() {
        return new hj1(this.f24250a, this.f24251b, this.f24252c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.r, this.s, this.t);
    }
}
