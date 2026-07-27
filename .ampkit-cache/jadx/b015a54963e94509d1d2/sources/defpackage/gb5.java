package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class gb5 extends vd5 implements yh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f21519a;

    public gb5(char[] cArr) {
        this.f21519a = cArr;
    }

    @Override // defpackage.yh5
    public String c() {
        return new String(this.f21519a);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.b(30);
        pd5Var.i(this.f21519a.length * 2);
        int i = 0;
        while (true) {
            char[] cArr = this.f21519a;
            if (i == cArr.length) {
                return;
            }
            char c2 = cArr[i];
            pd5Var.b((byte) (c2 >> '\b'));
            pd5Var.b((byte) c2);
            i++;
        }
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (!(vd5Var instanceof gb5)) {
            return false;
        }
        char[] cArr = this.f21519a;
        char[] cArr2 = ((gb5) vd5Var).f21519a;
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

    @Override // defpackage.pa5
    public int hashCode() {
        char[] cArr = this.f21519a;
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

    @Override // defpackage.vd5
    public int i() {
        return (this.f21519a.length * 2) + ue5.a(this.f21519a.length * 2) + 1;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return c();
    }
}
