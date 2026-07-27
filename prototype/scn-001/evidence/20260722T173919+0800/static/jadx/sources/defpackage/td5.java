package defpackage;

import java.io.IOException;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes6.dex */
public class td5 extends pe5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f26470b;

    public td5(byte[] bArr) {
        this.f26470b = bArr;
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        byte[] bArr = this.f26470b;
        if (bArr != null) {
            pd5Var.e(48, bArr);
        } else {
            super.l().g(pd5Var);
        }
    }

    @Override // defpackage.vd5
    public int i() {
        byte[] bArr = this.f26470b;
        return bArr != null ? ue5.a(bArr.length) + 1 + this.f26470b.length : super.l().i();
    }

    @Override // defpackage.pe5, defpackage.vd5
    public vd5 k() {
        if (this.f26470b != null) {
            q();
        }
        return super.k();
    }

    @Override // defpackage.pe5, defpackage.vd5
    public vd5 l() {
        if (this.f26470b != null) {
            q();
        }
        return super.l();
    }

    @Override // defpackage.pe5
    public synchronized wx4 m(int i) {
        if (this.f26470b != null) {
            q();
        }
        return (wx4) this.f25226a.elementAt(i);
    }

    @Override // defpackage.pe5
    public synchronized Enumeration o() {
        byte[] bArr = this.f26470b;
        if (bArr == null) {
            return this.f25226a.elements();
        }
        return new md5(bArr);
    }

    @Override // defpackage.pe5
    public synchronized int p() {
        if (this.f26470b != null) {
            q();
        }
        return this.f25226a.size();
    }

    public final void q() {
        md5 md5Var = new md5(this.f26470b);
        while (md5Var.hasMoreElements()) {
            this.f25226a.addElement(md5Var.nextElement());
        }
        this.f26470b = null;
    }
}
