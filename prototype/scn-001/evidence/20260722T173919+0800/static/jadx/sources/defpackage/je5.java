package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class je5 extends bh5 implements em5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f23049a;

    public je5(char[] cArr) {
        this.f23049a = cArr;
    }

    @Override // defpackage.em5
    public String c() {
        return new String(this.f23049a);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        char[] cArr = this.f23049a;
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i;
            }
            i = (i * 257) ^ cArr[length];
        }
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.b(30);
        tg5Var.i(this.f23049a.length * 2);
        int i = 0;
        while (true) {
            char[] cArr = this.f23049a;
            if (i == cArr.length) {
                return;
            }
            char c2 = cArr[i];
            tg5Var.b((byte) (c2 >> '\b'));
            tg5Var.b((byte) c2);
            i++;
        }
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (!(bh5Var instanceof je5)) {
            return false;
        }
        char[] cArr = this.f23049a;
        char[] cArr2 = ((je5) bh5Var).f23049a;
        if (cArr != cArr2) {
            if (cArr == null || cArr2 == null || cArr.length != cArr2.length) {
                return false;
            }
            for (int i = 0; i != cArr.length; i++) {
                if (cArr[i] != cArr2[i]) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.bh5
    public int k() {
        return (this.f23049a.length * 2) + wl5.a(this.f23049a.length * 2) + 1;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public String toString() {
        return c();
    }
}
