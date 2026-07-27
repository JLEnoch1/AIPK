package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class gy2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wq f21687b;

    public gy2(wq wqVar) {
        this(wqVar, 16384);
    }

    public long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = this.f21687b.get(this.f21686a);
        long j = 0;
        while (true) {
            try {
                int i = inputStream.read(bArr, 0, this.f21686a);
                if (i == -1) {
                    return j;
                }
                outputStream.write(bArr, 0, i);
                j += (long) i;
            } finally {
                this.f21687b.release(bArr);
            }
        }
    }

    public gy2(wq wqVar, int i) {
        kz2.b(i > 0);
        this.f21686a = i;
        this.f21687b = wqVar;
    }
}
