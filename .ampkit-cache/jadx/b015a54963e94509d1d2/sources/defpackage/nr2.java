package defpackage;

import okio.b;

/* JADX INFO: loaded from: classes5.dex */
public final class nr2 implements in3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xp f24629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private xd3 f24630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24631c;
    private boolean d;
    private long e;
    private final hq f;

    public nr2(hq hqVar) {
        pn1.f(hqVar, "upstream");
        this.f = hqVar;
        xp buffer = hqVar.getBuffer();
        this.f24629a = buffer;
        xd3 xd3Var = buffer.f27826a;
        this.f24630b = xd3Var;
        this.f24631c = xd3Var != null ? xd3Var.f27733b : -1;
    }

    @Override // defpackage.in3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    @Override // defpackage.in3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(xp xpVar, long j) {
        xd3 xd3Var;
        pn1.f(xpVar, "sink");
        boolean z = false;
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.d)) {
            throw new IllegalStateException("closed".toString());
        }
        xd3 xd3Var2 = this.f24630b;
        if (xd3Var2 == null) {
            z = true;
        } else {
            xd3 xd3Var3 = this.f24629a.f27826a;
            if (xd3Var2 == xd3Var3) {
                int i = this.f24631c;
                pn1.c(xd3Var3);
                if (i == xd3Var3.f27733b) {
                }
            }
        }
        if (!z) {
            throw new IllegalStateException("Peek source is invalid because upstream source was used".toString());
        }
        if (j == 0) {
            return 0L;
        }
        if (!this.f.request(this.e + 1)) {
            return -1L;
        }
        if (this.f24630b == null && (xd3Var = this.f24629a.f27826a) != null) {
            this.f24630b = xd3Var;
            pn1.c(xd3Var);
            this.f24631c = xd3Var.f27733b;
        }
        long jMin = Math.min(j, this.f24629a.size() - this.e);
        this.f24629a.D(xpVar, this.e, jMin);
        this.e += jMin;
        return jMin;
    }

    @Override // defpackage.in3
    public b timeout() {
        return this.f.timeout();
    }
}
