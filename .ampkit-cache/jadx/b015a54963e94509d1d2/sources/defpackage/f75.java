package defpackage;

import com.icinfo.util.Strings;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class f75 extends bh5 implements em5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f20722a;

    public f75(byte[] bArr) {
        this.f20722a = fo4.c(bArr);
    }

    @Override // defpackage.em5
    public String c() {
        return Strings.a(this.f20722a);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(this.f20722a);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(20, this.f20722a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof f75) {
            return fo4.b(this.f20722a, ((f75) bh5Var).f20722a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f20722a.length) + 1 + this.f20722a.length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public String toString() {
        return Strings.a(this.f20722a);
    }
}
