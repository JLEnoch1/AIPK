package defpackage;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ck5 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f2515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2516b;

    public ck5(InputStream inputStream, int i) {
        this.f2515a = inputStream;
        this.f2516b = i;
    }

    public int h() {
        return this.f2516b;
    }

    public void m(boolean z) {
        InputStream inputStream = this.f2515a;
        if (inputStream instanceof wh5) {
            wh5 wh5Var = (wh5) inputStream;
            wh5Var.f = z;
            wh5Var.b();
        }
    }
}
