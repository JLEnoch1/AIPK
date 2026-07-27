package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import okio.b;

/* JADX INFO: loaded from: classes5.dex */
public interface im3 extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;

    b timeout();

    void write(xp xpVar, long j) throws IOException;
}
