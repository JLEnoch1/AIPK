package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
public final class yk1 implements in3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f28433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final hq f28434c;
    private final Inflater d;

    public yk1(hq hqVar, Inflater inflater) {
        pn1.f(hqVar, "source");
        pn1.f(inflater, "inflater");
        this.f28434c = hqVar;
        this.d = inflater;
    }

    private final void q() throws IOException {
        int i = this.f28432a;
        if (i == 0) {
            return;
        }
        int remaining = i - this.d.getRemaining();
        this.f28432a -= remaining;
        this.f28434c.skip(remaining);
    }

    public final long b(xp xpVar, long j) throws IOException {
        pn1.f(xpVar, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.f28433b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return 0L;
        }
        try {
            xd3 xd3VarJ0 = xpVar.J0(1);
            int iMin = (int) Math.min(j, 8192 - xd3VarJ0.f27734c);
            h();
            int iInflate = this.d.inflate(xd3VarJ0.f27732a, xd3VarJ0.f27734c, iMin);
            q();
            if (iInflate > 0) {
                xd3VarJ0.f27734c += iInflate;
                long j2 = iInflate;
                xpVar.C0(xpVar.size() + j2);
                return j2;
            }
            if (xd3VarJ0.f27733b == xd3VarJ0.f27734c) {
                xpVar.f27826a = xd3VarJ0.b();
                be3.b(xd3VarJ0);
            }
            return 0L;
        } catch (DataFormatException e) {
            throw new IOException(e);
        }
    }

    @Override // defpackage.in3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f28433b) {
            return;
        }
        this.d.end();
        this.f28433b = true;
        this.f28434c.close();
    }

    public final boolean h() throws IOException {
        if (!this.d.needsInput()) {
            return false;
        }
        if (this.f28434c.c0()) {
            return true;
        }
        xd3 xd3Var = this.f28434c.getBuffer().f27826a;
        pn1.c(xd3Var);
        int i = xd3Var.f27734c;
        int i2 = xd3Var.f27733b;
        int i3 = i - i2;
        this.f28432a = i3;
        this.d.setInput(xd3Var.f27732a, i2, i3);
        return false;
    }

    @Override // defpackage.in3
    public long read(xp xpVar, long j) throws IOException {
        pn1.f(xpVar, "sink");
        do {
            long jB = b(xpVar, j);
            if (jB > 0) {
                return jB;
            }
            if (this.d.finished() || this.d.needsDictionary()) {
                return -1L;
            }
        } while (!this.f28434c.c0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // defpackage.in3
    public b timeout() {
        return this.f28434c.timeout();
    }
}
