package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class rj5 extends xh5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25934b;

    public rj5(byte[] bArr) {
        this.f25934b = bArr;
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        byte[] bArr = this.f25934b;
        if (bArr != null) {
            tg5Var.e(48, bArr);
        } else {
            super.n().i(tg5Var);
        }
    }

    @Override // defpackage.bh5
    public int k() {
        byte[] bArr = this.f25934b;
        return bArr != null ? wl5.a(bArr.length) + 1 + this.f25934b.length : super.n().k();
    }

    @Override // defpackage.xh5, defpackage.bh5
    public bh5 m() {
        if (this.f25934b != null) {
            t();
        }
        return super.m();
    }

    @Override // defpackage.xh5, defpackage.bh5
    public bh5 n() {
        if (this.f25934b != null) {
            t();
        }
        return super.n();
    }

    @Override // defpackage.xh5
    public synchronized l65 o(int i) {
        if (this.f25934b != null) {
            t();
        }
        return (l65) this.f27760a.elementAt(i);
    }

    @Override // defpackage.xh5
    public synchronized Enumeration s() {
        byte[] bArr = this.f25934b;
        if (bArr == null) {
            return this.f27760a.elements();
        }
        return new dj5(bArr);
    }

    @Override // defpackage.xh5
    public synchronized int size() {
        if (this.f25934b != null) {
            t();
        }
        return this.f27760a.size();
    }

    public final void t() {
        dj5 dj5Var = new dj5(this.f25934b);
        while (dj5Var.hasMoreElements()) {
            this.f27760a.addElement(dj5Var.nextElement());
        }
        this.f25934b = null;
    }
}
