package okio;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
final class BlackholeSink implements Sink {
    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return Timeout.NONE;
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j6) throws EOFException {
        kotlin.jvm.internal.l.d(buffer, "source");
        buffer.skip(j6);
    }
}
