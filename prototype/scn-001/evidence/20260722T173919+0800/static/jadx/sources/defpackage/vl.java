package defpackage;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public final class vl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ul f27146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private qm f27147b;

    public vl(ul ulVar) {
        if (ulVar == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.f27146a = ulVar;
    }

    public vl a(int i, int i2, int i3, int i4) {
        return new vl(this.f27146a.a(this.f27146a.e().a(i, i2, i3, i4)));
    }

    public qm b() throws NotFoundException {
        if (this.f27147b == null) {
            this.f27147b = this.f27146a.b();
        }
        return this.f27147b;
    }

    public om c(int i, om omVar) throws NotFoundException {
        return this.f27146a.c(i, omVar);
    }

    public int d() {
        return this.f27146a.d();
    }

    public int e() {
        return this.f27146a.f();
    }

    public boolean f() {
        return this.f27146a.e().g();
    }

    public vl g() {
        return new vl(this.f27146a.a(this.f27146a.e().h()));
    }

    public String toString() {
        try {
            return b().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
