package defpackage;

import com.icinfo.util.Strings;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class xe5 extends bh5 implements vf5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f27746a;

    public xe5(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("string cannot be null");
        }
        this.f27746a = bArr;
    }

    @Override // defpackage.vf5
    public InputStream a() {
        return new ByteArrayInputStream(this.f27746a);
    }

    @Override // defpackage.zg5
    public bh5 d() {
        return this;
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(o());
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof xe5) {
            return fo4.b(this.f27746a, ((xe5) bh5Var).f27746a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public bh5 m() {
        return new am5(this.f27746a);
    }

    @Override // defpackage.bh5
    public bh5 n() {
        return new am5(this.f27746a);
    }

    public byte[] o() {
        return this.f27746a;
    }

    public String toString() {
        StringBuilder sbA = ko4.a("#");
        sbA.append(Strings.a(eu4.b(this.f27746a)));
        return sbA.toString();
    }
}
