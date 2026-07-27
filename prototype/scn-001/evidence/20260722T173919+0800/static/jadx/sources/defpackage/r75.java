package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class r75 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ch5 f25831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f25832b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f25833c;

    public r75(ch5 ch5Var) {
        this.f25831a = ch5Var;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        bd5 bd5Var;
        if (this.f25833c == null) {
            if (!this.f25832b || (bd5Var = (bd5) this.f25831a.a()) == null) {
                return -1;
            }
            this.f25832b = false;
            this.f25833c = bd5Var.a();
        }
        while (true) {
            int i = this.f25833c.read();
            if (i >= 0) {
                return i;
            }
            bd5 bd5Var2 = (bd5) this.f25831a.a();
            if (bd5Var2 == null) {
                this.f25833c = null;
                return -1;
            }
            this.f25833c = bd5Var2.a();
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        bd5 bd5Var;
        int i3 = 0;
        if (this.f25833c == null) {
            if (!this.f25832b || (bd5Var = (bd5) this.f25831a.a()) == null) {
                return -1;
            }
            this.f25832b = false;
            this.f25833c = bd5Var.a();
        }
        while (true) {
            int i4 = this.f25833c.read(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                bd5 bd5Var2 = (bd5) this.f25831a.a();
                if (bd5Var2 == null) {
                    this.f25833c = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.f25833c = bd5Var2.a();
            }
        }
    }
}
