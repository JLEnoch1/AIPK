package defpackage;

import com.icinfo.util.Strings;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class gt4 extends bh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f21650a;

    public gt4(byte[] bArr) {
        this.f21650a = bArr;
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(this.f21650a);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.b(23);
        int length = this.f21650a.length;
        tg5Var.i(length);
        for (int i = 0; i != length; i++) {
            tg5Var.b(this.f21650a[i]);
        }
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof gt4) {
            return fo4.b(this.f21650a, ((gt4) bh5Var).f21650a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        int length = this.f21650a.length;
        return wl5.a(length) + 1 + length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public String toString() {
        return Strings.a(this.f21650a);
    }
}
