package defpackage;

import java.io.EOFException;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
final class io implements im3 {
    @Override // defpackage.im3, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // defpackage.im3, java.io.Flushable
    public void flush() {
    }

    @Override // defpackage.im3
    public b timeout() {
        return b.NONE;
    }

    @Override // defpackage.im3
    public void write(xp xpVar, long j) throws EOFException {
        pn1.f(xpVar, "source");
        xpVar.skip(j);
    }
}
