package defpackage;

import com.icinfo.util.Strings;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class oj5 extends bh5 implements em5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f24856a;

    public oj5(byte[] bArr) {
        this.f24856a = bArr;
    }

    public static boolean o(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            if (str.charAt(length) > 127) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.em5
    public String c() {
        return Strings.a(this.f24856a);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(this.f24856a);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(22, this.f24856a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof oj5) {
            return fo4.b(this.f24856a, ((oj5) bh5Var).f24856a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f24856a.length) + 1 + this.f24856a.length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public String toString() {
        return Strings.a(this.f24856a);
    }

    public oj5(String str, boolean z) {
        if (str != null) {
            if (z && !o(str)) {
                throw new IllegalArgumentException("string contains illegal characters");
            }
            this.f24856a = Strings.c(str);
            return;
        }
        throw new NullPointerException("string cannot be null");
    }
}
