package defpackage;

import java.io.Closeable;
import java.io.IOException;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
public interface in3 extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    long read(xp xpVar, long j) throws IOException;

    b timeout();
}
