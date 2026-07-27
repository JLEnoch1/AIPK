package defpackage;

import com.icinfo.util.Strings;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class gx4 extends bh5 implements em5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f21679a;

    public gx4(byte[] bArr) {
        this.f21679a = bArr;
    }

    public static boolean o(String str) {
        for (int length = str.length() - 1; length >= 0; length--) {
            char cCharAt = str.charAt(length);
            if (cCharAt > 127) {
                return false;
            }
            if (('a' > cCharAt || cCharAt > 'z') && (('A' > cCharAt || cCharAt > 'Z') && (('0' > cCharAt || cCharAt > '9') && cCharAt != ' ' && cCharAt != ':' && cCharAt != '=' && cCharAt != '?'))) {
                switch (cCharAt) {
                    case '\'':
                    case '(':
                    case ')':
                        continue;
                    default:
                        switch (cCharAt) {
                            case '+':
                            case ',':
                            case '-':
                            case '.':
                            case '/':
                                break;
                            default:
                                return false;
                        }
                        break;
                }
            }
        }
        return true;
    }

    @Override // defpackage.em5
    public String c() {
        return Strings.a(this.f21679a);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(this.f21679a);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(19, this.f21679a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof gx4) {
            return fo4.b(this.f21679a, ((gx4) bh5Var).f21679a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f21679a.length) + 1 + this.f21679a.length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public String toString() {
        return Strings.a(this.f21679a);
    }

    public gx4(String str, boolean z) {
        if (z && !o(str)) {
            throw new IllegalArgumentException("string contains illegal characters");
        }
        this.f21679a = Strings.c(str);
    }
}
