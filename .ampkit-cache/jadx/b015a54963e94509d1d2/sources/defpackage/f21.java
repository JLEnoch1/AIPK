package defpackage;

import java.io.IOException;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f21 implements im3 {
    private final im3 delegate;

    public f21(im3 im3Var) {
        pn1.f(im3Var, "delegate");
        this.delegate = im3Var;
    }

    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final im3 m782deprecated_delegate() {
        return this.delegate;
    }

    @Override // defpackage.im3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    public final im3 delegate() {
        return this.delegate;
    }

    @Override // defpackage.im3, java.io.Flushable
    public void flush() throws IOException {
        this.delegate.flush();
    }

    @Override // defpackage.im3
    public b timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // defpackage.im3
    public void write(xp xpVar, long j) throws IOException {
        pn1.f(xpVar, "source");
        this.delegate.write(xpVar, j);
    }
}
