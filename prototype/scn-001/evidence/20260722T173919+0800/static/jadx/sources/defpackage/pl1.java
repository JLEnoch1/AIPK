package defpackage;

import java.io.IOException;
import java.io.InputStream;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
final class pl1 implements in3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f25270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f25271b;

    public pl1(InputStream inputStream, b bVar) {
        pn1.f(inputStream, "input");
        pn1.f(bVar, "timeout");
        this.f25270a = inputStream;
        this.f25271b = bVar;
    }

    @Override // defpackage.in3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25270a.close();
    }

    @Override // defpackage.in3
    public long read(xp xpVar, long j) throws IOException {
        pn1.f(xpVar, "sink");
        if (j == 0) {
            return 0L;
        }
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        try {
            this.f25271b.throwIfReached();
            xd3 xd3VarJ0 = xpVar.J0(1);
            int i = this.f25270a.read(xd3VarJ0.f27732a, xd3VarJ0.f27734c, (int) Math.min(j, 8192 - xd3VarJ0.f27734c));
            if (i != -1) {
                xd3VarJ0.f27734c += i;
                long j2 = i;
                xpVar.C0(xpVar.size() + j2);
                return j2;
            }
            if (xd3VarJ0.f27733b != xd3VarJ0.f27734c) {
                return -1L;
            }
            xpVar.f27826a = xd3VarJ0.b();
            be3.b(xd3VarJ0);
            return -1L;
        } catch (AssertionError e) {
            if (am2.e(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // defpackage.in3
    public b timeout() {
        return this.f25271b;
    }

    public String toString() {
        return "source(" + this.f25270a + ')';
    }
}
