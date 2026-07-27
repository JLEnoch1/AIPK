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
        To view partially-correct add '--show-bad-code' argument
    */
    public long read(defpackage.xp r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            defpackage.pn1.f(r9, r0)
            r0 = 0
            r1 = 1
            r2 = 0
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 < 0) goto Lf
            r5 = 1
            goto L10
        Lf:
            r5 = 0
        L10:
            if (r5 == 0) goto L87
            boolean r5 = r8.d
            r5 = r5 ^ r1
            if (r5 == 0) goto L7b
            xd3 r5 = r8.f24630b
            if (r5 == 0) goto L2a
            xp r6 = r8.f24629a
            xd3 r6 = r6.f27826a
            if (r5 != r6) goto L2b
            int r5 = r8.f24631c
            defpackage.pn1.c(r6)
            int r6 = r6.f27733b
            if (r5 != r6) goto L2b
        L2a:
            r0 = 1
        L2b:
            if (r0 == 0) goto L6f
            if (r4 != 0) goto L30
            return r2
        L30:
            hq r0 = r8.f
            long r1 = r8.e
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L40
            r9 = -1
            return r9
        L40:
            xd3 r0 = r8.f24630b
            if (r0 != 0) goto L53
            xp r0 = r8.f24629a
            xd3 r0 = r0.f27826a
            if (r0 == 0) goto L53
            r8.f24630b = r0
            defpackage.pn1.c(r0)
            int r0 = r0.f27733b
            r8.f24631c = r0
        L53:
            xp r0 = r8.f24629a
            long r0 = r0.size()
            long r2 = r8.e
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            xp r2 = r8.f24629a
            long r4 = r8.e
            r3 = r9
            r6 = r10
            r2.D(r3, r4, r6)
            long r0 = r8.e
            long r0 = r0 + r10
            r8.e = r0
            return r10
        L6f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L7b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L87:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr2.read(xp, long):long");
    }

    @Override // defpackage.in3
    public b timeout() {
        return this.f.timeout();
    }
}
