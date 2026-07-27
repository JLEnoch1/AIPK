package defpackage;

import com.icinfo.util.Strings;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class xc5 extends bh5 implements em5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27724a;

    public xc5(byte[] bArr) {
        this.f27724a = bArr;
    }

    @Override // defpackage.em5
    public String c() {
        return Strings.a(this.f27724a);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(this.f27724a);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(26, this.f27724a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof xc5) {
            return fo4.b(this.f27724a, ((xc5) bh5Var).f27724a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f27724a.length) + 1 + this.f27724a.length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public String toString() {
        return Strings.a(this.f27724a);
    }
}
