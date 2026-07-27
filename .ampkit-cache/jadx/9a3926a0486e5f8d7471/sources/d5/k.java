package d5;

import e5.p;
import e5.q;
import i5.f0;
import i5.h0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes.dex */
public class k extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f9424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private char[] f9425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p f9426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f9427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e5.i f9428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e5.j f9429f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e5.k f9435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f9436o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b5.a f9430g = new b5.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b5.e f9431h = new b5.e();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CRC32 f9432k = new CRC32();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private h0 f9433l = new h0();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f9434m = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f9437p = true;

    public k(OutputStream outputStream, char[] cArr, e5.k kVar, p pVar) throws IOException {
        if (kVar.a() < 512) {
            throw new IllegalArgumentException("Buffer size cannot be less than 512 bytes");
        }
        d dVar = new d(outputStream);
        this.f9424a = dVar;
        this.f9425b = cArr;
        this.f9435n = kVar;
        this.f9426c = g(pVar, dVar);
        this.f9436o = false;
        l();
    }

    private void b() throws IOException {
        if (this.f9436o) {
            throw new IOException("Stream is closed");
        }
    }

    private void c(q qVar) throws IOException {
        e5.i iVarD = this.f9430g.d(qVar, this.f9424a.g(), this.f9424a.a(), this.f9435n.b(), this.f9433l);
        this.f9428e = iVarD;
        iVarD.W(this.f9424a.e());
        e5.j jVarF = this.f9430g.f(this.f9428e);
        this.f9429f = jVarF;
        this.f9431h.p(this.f9426c, jVarF, this.f9424a, this.f9435n.b());
    }

    private b d(j jVar, q qVar) throws a5.a {
        if (!qVar.o()) {
            return new f(jVar, qVar, null);
        }
        char[] cArr = this.f9425b;
        if (cArr == null || cArr.length == 0) {
            throw new a5.a("password not set");
        }
        if (qVar.f() == f5.e.AES) {
            return new a(jVar, qVar, this.f9425b);
        }
        if (qVar.f() == f5.e.ZIP_STANDARD) {
            return new l(jVar, qVar, this.f9425b);
        }
        f5.e eVarF = qVar.f();
        f5.e eVar = f5.e.ZIP_STANDARD_VARIANT_STRONG;
        if (eVarF != eVar) {
            throw new a5.a("Invalid encryption method");
        }
        throw new a5.a(eVar + " encryption method is not supported");
    }

    private c e(b bVar, q qVar) {
        return qVar.d() == f5.d.DEFLATE ? new e(bVar, qVar.c(), this.f9435n.a()) : new i(bVar);
    }

    private c f(q qVar) {
        return e(d(new j(this.f9424a), qVar), qVar);
    }

    private p g(p pVar, d dVar) {
        if (pVar == null) {
            pVar = new p();
        }
        if (dVar.g()) {
            pVar.l(true);
            pVar.m(dVar.f());
        }
        return pVar;
    }

    private void i() {
        this.f9434m = 0L;
        this.f9432k.reset();
        this.f9427d.close();
    }

    private void j(q qVar) {
        if (qVar.d() == f5.d.STORE && qVar.h() < 0 && !f0.t(qVar.k()) && qVar.u()) {
            throw new IllegalArgumentException("uncompressed size should be set for zip entries of compression type store");
        }
    }

    private boolean k(e5.i iVar) {
        if (iVar.r() && iVar.g().equals(f5.e.AES)) {
            return iVar.c().d().equals(f5.b.ONE);
        }
        return true;
    }

    private void l() throws IOException {
        if (this.f9424a.g()) {
            this.f9433l.j(this.f9424a, (int) b5.c.SPLIT_ZIP.getValue());
        }
    }

    public e5.i a() throws IOException {
        this.f9427d.a();
        long jB = this.f9427d.b();
        this.f9428e.u(jB);
        this.f9429f.u(jB);
        this.f9428e.I(this.f9434m);
        this.f9429f.I(this.f9434m);
        if (k(this.f9428e)) {
            this.f9428e.w(this.f9432k.getValue());
            this.f9429f.w(this.f9432k.getValue());
        }
        this.f9426c.c().add(this.f9429f);
        this.f9426c.a().a().add(this.f9428e);
        if (this.f9429f.q()) {
            this.f9431h.n(this.f9429f, this.f9424a);
        }
        i();
        this.f9437p = true;
        return this.f9428e;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f9437p) {
            a();
        }
        this.f9426c.b().n(this.f9424a.d());
        this.f9431h.d(this.f9426c, this.f9424a, this.f9435n.b());
        this.f9424a.close();
        this.f9436o = true;
    }

    public void h(q qVar) throws IOException {
        j(qVar);
        q qVar2 = new q(qVar);
        if (f0.t(qVar.k())) {
            qVar2.D(false);
            qVar2.w(f5.d.STORE);
            qVar2.x(false);
        }
        c(qVar2);
        this.f9427d = f(qVar2);
        this.f9437p = false;
    }

    @Override // java.io.OutputStream
    public void write(int i6) throws IOException {
        write(new byte[]{(byte) i6});
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i6, int i7) throws IOException {
        b();
        this.f9432k.update(bArr, i6, i7);
        this.f9427d.write(bArr, i6, i7);
        this.f9434m += (long) i7;
    }
}
