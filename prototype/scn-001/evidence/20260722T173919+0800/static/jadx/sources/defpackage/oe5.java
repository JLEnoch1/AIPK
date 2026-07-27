package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class oe5 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f24809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24810b;

    public oe5(InputStream inputStream, int i) {
        this.f24809a = inputStream;
        this.f24810b = i;
    }

    public int h() {
        return this.f24810b;
    }

    public void m(boolean z) {
        InputStream inputStream = this.f24809a;
        if (inputStream instanceof zc5) {
            zc5 zc5Var = (zc5) inputStream;
            zc5Var.f = z;
            zc5Var.b();
        }
    }
}
