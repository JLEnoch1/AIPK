package io.sentry;

import defpackage.ff1;
import defpackage.hg1;
import java.io.StringReader;
import java.nio.charset.Charset;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class h implements ff1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f22663b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hg1 f22664a;

    public h(hg1 hg1Var) {
        this.f22664a = hg1Var;
    }

    private p0 b(byte[] bArr, int i, int i2) {
        StringReader stringReader = new StringReader(new String(bArr, i, i2, f22663b));
        try {
            p0 p0Var = (p0) this.f22664a.c(stringReader, p0.class);
            stringReader.close();
            return p0Var;
        } catch (Throwable th) {
            try {
                stringReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private f1 c(byte[] bArr, int i, int i2) {
        StringReader stringReader = new StringReader(new String(bArr, i, i2, f22663b));
        try {
            f1 f1Var = (f1) this.f22664a.c(stringReader, f1.class);
            stringReader.close();
            return f1Var;
        } catch (Throwable th) {
            try {
                stringReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r11 = new defpackage.if3(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0089, code lost:
    
        return r11;
     */
    @Override // defpackage.ff1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.if3 a(java.io.InputStream r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.h.a(java.io.InputStream):if3");
    }
}
