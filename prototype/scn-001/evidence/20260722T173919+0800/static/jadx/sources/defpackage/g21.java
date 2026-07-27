package defpackage;

import java.io.IOException;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g21 implements in3 {
    private final in3 delegate;

    public g21(in3 in3Var) {
        pn1.f(in3Var, "delegate");
        this.delegate = in3Var;
    }

    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final in3 m783deprecated_delegate() {
        return this.delegate;
    }

    @Override // defpackage.in3, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    public final in3 delegate() {
        return this.delegate;
    }

    @Override // defpackage.in3
    public long read(xp xpVar, long j) throws IOException {
        pn1.f(xpVar, "sink");
        return this.delegate.read(xpVar, j);
    }

    @Override // defpackage.in3
    public b timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
