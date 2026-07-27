package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
public final class ub1 implements in3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte f26751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l43 f26752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Inflater f26753c;
    private final yk1 d;
    private final CRC32 e;

    public ub1(in3 in3Var) {
        pn1.f(in3Var, "source");
        l43 l43Var = new l43(in3Var);
        this.f26752b = l43Var;
        Inflater inflater = new Inflater(true);
        this.f26753c = inflater;
        this.d = new yk1(l43Var, inflater);
        this.e = new CRC32();
    }

    private final void b(String str, int i, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
        pn1.e(str2, "java.lang.String.format(this, *args)");
        throw new IOException(str2);
    }

    private final void h() throws IOException {
        this.f26752b.L(10L);
        byte bH = this.f26752b.f23805a.H(3L);
        boolean z = ((bH >> 1) & 1) == 1;
        if (z) {
            r(this.f26752b.f23805a, 0L, 10L);
        }
        b("ID1ID2", 8075, this.f26752b.readShort());
        this.f26752b.skip(8L);
        if (((bH >> 2) & 1) == 1) {
            this.f26752b.L(2L);
            if (z) {
                r(this.f26752b.f23805a, 0L, 2L);
            }
            long jP0 = this.f26752b.f23805a.p0();
            this.f26752b.L(jP0);
            if (z) {
                r(this.f26752b.f23805a, 0L, jP0);
            }
            this.f26752b.skip(jP0);
        }
        if (((bH >> 3) & 1) == 1) {
            long jB = this.f26752b.b((byte) 0);
            if (jB == -1) {
                throw new EOFException();
            }
            if (z) {
                r(this.f26752b.f23805a, 0L, jB + 1);
            }
            this.f26752b.skip(jB + 1);
        }
        if (((bH >> 4) & 1) == 1) {
            long jB2 = this.f26752b.b((byte) 0);
            if (jB2 == -1) {
                throw new EOFException();
            }
            if (z) {
                r(this.f26752b.f23805a, 0L, jB2 + 1);
            }
            this.f26752b.skip(jB2 + 1);
        }
        if (z) {
            b("FHCRC", this.f26752b.q(), (short) this.e.getValue());
            this.e.reset();
        }
    }

    private final void q() throws IOException {
        b("CRC", this.f26752b.h(), (int) this.e.getValue());
        b("ISIZE", this.f26752b.h(), (int) this.f26753c.getBytesWritten());
    }

    private final void r(xp xpVar, long j, long j2) {
        xd3 xd3Var = xpVar.f27826a;
        pn1.c(xd3Var);
        while (true) {
            int i = xd3Var.f27734c;
            int i2 = xd3Var.f27733b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            xd3Var = xd3Var.f;
            pn1.c(xd3Var);
        }
        while (j2 > 0) {
            int i3 = (int) (((long) xd3Var.f27733b) + j);
            int iMin = (int) Math.min(xd3Var.f27734c - i3, j2);
            this.e.update(xd3Var.f27732a, i3, iMin);
            j2 -= (long) iMin;
            xd3Var = xd3Var.f;
            pn1.c(xd3Var);
            j = 0;
        }
    }

    @Override // defpackage.in3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.d.close();
    }

    @Override // defpackage.in3
    public long read(xp xpVar, long j) throws IOException {
        pn1.f(xpVar, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (j == 0) {
            return 0L;
        }
        if (this.f26751a == 0) {
            h();
            this.f26751a = (byte) 1;
        }
        if (this.f26751a == 1) {
            long size = xpVar.size();
            long j2 = this.d.read(xpVar, j);
            if (j2 != -1) {
                r(xpVar, size, j2);
                return j2;
            }
            this.f26751a = (byte) 2;
        }
        if (this.f26751a == 2) {
            q();
            this.f26751a = (byte) 3;
            if (!this.f26752b.c0()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // defpackage.in3
    public b timeout() {
        return this.f26752b.timeout();
    }
}
