package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class jd5 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xl5 f23036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f23037b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InputStream f23038c;

    public jd5(xl5 xl5Var) {
        this.f23036a = xl5Var;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        vf5 vf5Var;
        int i3 = 0;
        if (this.f23038c == null) {
            if (!this.f23037b || (vf5Var = (vf5) this.f23036a.a()) == null) {
                return -1;
            }
            this.f23037b = false;
            this.f23038c = vf5Var.a();
        }
        while (true) {
            int i4 = this.f23038c.read(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                vf5 vf5Var2 = (vf5) this.f23036a.a();
                if (vf5Var2 == null) {
                    this.f23038c = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.f23038c = vf5Var2.a();
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        vf5 vf5Var;
        if (this.f23038c == null) {
            if (!this.f23037b || (vf5Var = (vf5) this.f23036a.a()) == null) {
                return -1;
            }
            this.f23037b = false;
            this.f23038c = vf5Var.a();
        }
        while (true) {
            int i = this.f23038c.read();
            if (i >= 0) {
                return i;
            }
            vf5 vf5Var2 = (vf5) this.f23036a.a();
            if (vf5Var2 == null) {
                this.f23038c = null;
                return -1;
            }
            this.f23038c = vf5Var2.a();
        }
    }
}
