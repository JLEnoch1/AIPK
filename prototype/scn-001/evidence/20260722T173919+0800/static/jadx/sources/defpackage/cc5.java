package defpackage;

import com.icinfo.util.Strings;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class cc5 extends bh5 implements em5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2469a;

    public cc5(byte[] bArr) {
        this.f2469a = fo4.c(bArr);
    }

    @Override // defpackage.em5
    public String c() {
        return Strings.a(this.f2469a);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(this.f2469a);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(21, this.f2469a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof cc5) {
            return fo4.b(this.f2469a, ((cc5) bh5Var).f2469a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f2469a.length) + 1 + this.f2469a.length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }
}
