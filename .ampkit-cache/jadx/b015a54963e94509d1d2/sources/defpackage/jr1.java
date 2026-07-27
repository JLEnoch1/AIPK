package defpackage;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes5.dex */
public final class jr1 implements pl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xr1 f23150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ir1 f23151b;

    public jr1(Writer writer, int i) {
        this.f23150a = new xr1(writer);
        this.f23151b = new ir1(i);
    }

    @Override // defpackage.pl2
    public pl2 i(String str) throws IOException {
        this.f23150a.H(str);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public jr1 g() throws IOException {
        this.f23150a.w();
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public jr1 beginObject() throws IOException {
        this.f23150a.A();
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public jr1 e() throws IOException {
        this.f23150a.E();
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public jr1 endObject() throws IOException {
        this.f23150a.F();
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public jr1 f(String str) throws IOException {
        this.f23150a.I(str);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public jr1 l() throws IOException {
        this.f23150a.M();
        return this;
    }

    public void s(String str) {
        this.f23150a.V(str);
    }

    @Override // defpackage.pl2
    public void setLenient(boolean z) {
        this.f23150a.setLenient(z);
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public jr1 b(double d) throws IOException {
        this.f23150a.k0(d);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public jr1 a(long j) throws IOException {
        this.f23150a.l0(j);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public jr1 d(mf1 mf1Var, Object obj) throws IOException {
        this.f23151b.a(this, mf1Var, obj);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public jr1 k(Boolean bool) throws IOException {
        this.f23150a.o0(bool);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public jr1 j(Number number) throws IOException {
        this.f23150a.p0(number);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public jr1 h(String str) throws IOException {
        this.f23150a.t0(str);
        return this;
    }

    @Override // defpackage.pl2
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public jr1 c(boolean z) throws IOException {
        this.f23150a.v0(z);
        return this;
    }
}
