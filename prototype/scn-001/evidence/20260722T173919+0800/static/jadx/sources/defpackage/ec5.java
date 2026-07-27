package defpackage;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ec5 extends vd5 implements bd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f20454a;

    public ec5(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("string cannot be null");
        }
        this.f20454a = bArr;
    }

    @Override // defpackage.bd5
    public InputStream a() {
        return new ByteArrayInputStream(this.f20454a);
    }

    @Override // defpackage.bc5
    public vd5 d() {
        return this;
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof ec5) {
            return ip4.b(this.f20454a, ((ec5) vd5Var).f20454a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(m());
    }

    @Override // defpackage.vd5
    public vd5 k() {
        return new xg5(this.f20454a);
    }

    @Override // defpackage.vd5
    public vd5 l() {
        return new xg5(this.f20454a);
    }

    public byte[] m() {
        return this.f20454a;
    }

    public String toString() {
        StringBuilder sbA = ko4.a("#");
        sbA.append(new String(yt4.b(this.f20454a)));
        return sbA.toString();
    }
}
