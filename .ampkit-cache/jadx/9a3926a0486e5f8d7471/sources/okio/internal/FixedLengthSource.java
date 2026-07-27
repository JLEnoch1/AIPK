package okio.internal;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.internal.l;
import okio.Buffer;
import okio.ForwardingSource;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public final class FixedLengthSource extends ForwardingSource {
    private long bytesReceived;
    private final long size;
    private final boolean truncate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedLengthSource(Source source, long j6, boolean z5) {
        super(source);
        l.d(source, "delegate");
        this.size = j6;
        this.truncate = z5;
    }

    private final void truncateToSize(Buffer buffer, long j6) throws EOFException {
        Buffer buffer2 = new Buffer();
        buffer2.writeAll(buffer);
        buffer.write(buffer2, j6);
        buffer2.clear();
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(Buffer buffer, long j6) throws IOException {
        l.d(buffer, "sink");
        long j7 = this.bytesReceived;
        long j8 = this.size;
        if (j7 > j8) {
            j6 = 0;
        } else if (this.truncate) {
            long j9 = j8 - j7;
            if (j9 == 0) {
                return -1L;
            }
            j6 = Math.min(j6, j9);
        }
        long j10 = super.read(buffer, j6);
        if (j10 != -1) {
            this.bytesReceived += j10;
        }
        long j11 = this.bytesReceived;
        long j12 = this.size;
        if ((j11 >= j12 || j10 != -1) && j11 <= j12) {
            return j10;
        }
        if (j10 > 0 && j11 > j12) {
            truncateToSize(buffer, buffer.size() - (this.bytesReceived - this.size));
        }
        throw new IOException("expected " + this.size + " bytes but got " + this.bytesReceived);
    }
}
