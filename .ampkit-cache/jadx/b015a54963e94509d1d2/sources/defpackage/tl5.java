package defpackage;

import com.icinfo.util.Strings;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class tl5 extends bh5 implements em5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f26532a;

    public tl5(byte[] bArr) {
        this.f26532a = bArr;
    }

    @Override // defpackage.em5
    public String c() {
        return Strings.a(this.f26532a);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(this.f26532a);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(18, this.f26532a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof tl5) {
            return fo4.b(this.f26532a, ((tl5) bh5Var).f26532a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f26532a.length) + 1 + this.f26532a.length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public String toString() {
        return Strings.a(this.f26532a);
    }
}
