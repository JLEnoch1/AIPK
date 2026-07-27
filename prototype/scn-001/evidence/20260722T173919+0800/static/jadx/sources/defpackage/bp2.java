package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
final class bp2 implements im3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f2204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f2205b;

    public bp2(OutputStream outputStream, b bVar) {
        pn1.f(outputStream, "out");
        pn1.f(bVar, "timeout");
        this.f2204a = outputStream;
        this.f2205b = bVar;
    }

    @Override // defpackage.im3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2204a.close();
    }

    @Override // defpackage.im3, java.io.Flushable
    public void flush() throws IOException {
        this.f2204a.flush();
    }

    @Override // defpackage.im3
    public b timeout() {
        return this.f2205b;
    }

    public String toString() {
        return "sink(" + this.f2204a + ')';
    }

    @Override // defpackage.im3
    public void write(xp xpVar, long j) throws IOException {
        pn1.f(xpVar, "source");
        d.b(xpVar.size(), 0L, j);
        while (j > 0) {
            this.f2205b.throwIfReached();
            xd3 xd3Var = xpVar.f27826a;
            pn1.c(xd3Var);
            int iMin = (int) Math.min(j, xd3Var.f27734c - xd3Var.f27733b);
            this.f2204a.write(xd3Var.f27732a, xd3Var.f27733b, iMin);
            xd3Var.f27733b += iMin;
            long j2 = iMin;
            j -= j2;
            xpVar.C0(xpVar.size() - j2);
            if (xd3Var.f27733b == xd3Var.f27734c) {
                xpVar.f27826a = xd3Var.b();
                be3.b(xd3Var);
            }
        }
    }
}
