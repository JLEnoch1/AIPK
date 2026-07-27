package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.r;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class sq implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ts0 f26286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private ns0 f26287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private os0 f26288c;

    public sq(ts0 ts0Var) {
        this.f26286a = ts0Var;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, long j2) {
        ((ns0) mf.e(this.f26287b)).a(j, j2);
    }

    @Override // com.google.android.exoplayer2.source.r
    public void b() {
        ns0 ns0Var = this.f26287b;
        if (ns0Var instanceof gc2) {
            ((gc2) ns0Var).j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    @Override // com.google.android.exoplayer2.source.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(defpackage.t70 r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, defpackage.ps0 r15) throws java.io.IOException {
        /*
            r7 = this;
            te0 r6 = new te0
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.f26288c = r6
            ns0 r8 = r7.f26287b
            if (r8 == 0) goto L10
            return
        L10:
            ts0 r8 = r7.f26286a
            ns0[] r8 = r8.a(r9, r10)
            int r10 = r8.length
            r13 = 0
            r14 = 1
            if (r10 != r14) goto L20
            r8 = r8[r13]
            r7.f26287b = r8
            goto L75
        L20:
            int r10 = r8.length
            r0 = 0
        L22:
            if (r0 >= r10) goto L71
            r1 = r8[r0]
            boolean r2 = r1.e(r6)     // Catch: java.lang.Throwable -> L42 java.io.EOFException -> L57
            if (r2 == 0) goto L35
            r7.f26287b = r1     // Catch: java.lang.Throwable -> L42 java.io.EOFException -> L57
            defpackage.mf.g(r14)
            r6.e()
            goto L71
        L35:
            ns0 r1 = r7.f26287b
            if (r1 != 0) goto L67
            long r1 = r6.getPosition()
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 != 0) goto L65
            goto L67
        L42:
            r8 = move-exception
            ns0 r9 = r7.f26287b
            if (r9 != 0) goto L4f
            long r9 = r6.getPosition()
            int r15 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r15 != 0) goto L50
        L4f:
            r13 = 1
        L50:
            defpackage.mf.g(r13)
            r6.e()
            throw r8
        L57:
            ns0 r1 = r7.f26287b
            if (r1 != 0) goto L67
            long r1 = r6.getPosition()
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 != 0) goto L65
            goto L67
        L65:
            r1 = 0
            goto L68
        L67:
            r1 = 1
        L68:
            defpackage.mf.g(r1)
            r6.e()
            int r0 = r0 + 1
            goto L22
        L71:
            ns0 r10 = r7.f26287b
            if (r10 == 0) goto L7b
        L75:
            ns0 r8 = r7.f26287b
            r8.c(r15)
            return
        L7b:
            com.google.android.exoplayer2.source.UnrecognizedInputFormatException r10 = new com.google.android.exoplayer2.source.UnrecognizedInputFormatException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "None of the available extractors ("
            r11.append(r12)
            java.lang.String r8 = defpackage.p54.M(r8)
            r11.append(r8)
            java.lang.String r8 = ") could read the stream."
            r11.append(r8)
            java.lang.String r8 = r11.toString()
            java.lang.Object r9 = defpackage.mf.e(r9)
            android.net.Uri r9 = (android.net.Uri) r9
            r10.<init>(r8, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq.c(t70, android.net.Uri, java.util.Map, long, long, ps0):void");
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        os0 os0Var = this.f26288c;
        if (os0Var != null) {
            return os0Var.getPosition();
        }
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.r
    public int e(my2 my2Var) throws IOException {
        return ((ns0) mf.e(this.f26287b)).d((os0) mf.e(this.f26288c), my2Var);
    }

    @Override // com.google.android.exoplayer2.source.r
    public void release() {
        ns0 ns0Var = this.f26287b;
        if (ns0Var != null) {
            ns0Var.release();
            this.f26287b = null;
        }
        this.f26288c = null;
    }
}
