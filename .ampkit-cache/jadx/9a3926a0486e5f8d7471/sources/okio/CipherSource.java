package okio;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;

/* JADX INFO: loaded from: classes.dex */
public final class CipherSource implements Source {
    private final int blockSize;
    private final Buffer buffer;
    private final Cipher cipher;
    private boolean closed;

    /* JADX INFO: renamed from: final, reason: not valid java name */
    private boolean f0final;
    private final BufferedSource source;

    public CipherSource(BufferedSource bufferedSource, Cipher cipher) {
        kotlin.jvm.internal.l.d(bufferedSource, "source");
        kotlin.jvm.internal.l.d(cipher, "cipher");
        this.source = bufferedSource;
        this.cipher = cipher;
        int blockSize = cipher.getBlockSize();
        this.blockSize = blockSize;
        this.buffer = new Buffer();
        if (blockSize > 0) {
            return;
        }
        throw new IllegalArgumentException(("Block cipher required " + cipher).toString());
    }

    private final void doFinal() throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int outputSize = this.cipher.getOutputSize(0);
        if (outputSize == 0) {
            return;
        }
        Segment segmentWritableSegment$okio = this.buffer.writableSegment$okio(outputSize);
        int iDoFinal = this.cipher.doFinal(segmentWritableSegment$okio.data, segmentWritableSegment$okio.pos);
        segmentWritableSegment$okio.limit += iDoFinal;
        Buffer buffer = this.buffer;
        buffer.setSize$okio(buffer.size() + ((long) iDoFinal));
        if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
            this.buffer.head = segmentWritableSegment$okio.pop();
            SegmentPool.recycle(segmentWritableSegment$okio);
        }
    }

    private final void refill() throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        while (this.buffer.size() == 0 && !this.f0final) {
            if (this.source.exhausted()) {
                this.f0final = true;
                doFinal();
                return;
            }
            update();
        }
    }

    private final void update() throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        Segment segment = this.source.getBuffer().head;
        kotlin.jvm.internal.l.b(segment);
        int i6 = segment.limit;
        int i7 = segment.pos;
        do {
            i6 -= i7;
            int outputSize = this.cipher.getOutputSize(i6);
            if (outputSize <= 8192) {
                Segment segmentWritableSegment$okio = this.buffer.writableSegment$okio(outputSize);
                int iUpdate = this.cipher.update(segment.data, segment.pos, i6, segmentWritableSegment$okio.data, segmentWritableSegment$okio.pos);
                this.source.skip(i6);
                segmentWritableSegment$okio.limit += iUpdate;
                Buffer buffer = this.buffer;
                buffer.setSize$okio(buffer.size() + ((long) iUpdate));
                if (segmentWritableSegment$okio.pos == segmentWritableSegment$okio.limit) {
                    this.buffer.head = segmentWritableSegment$okio.pop();
                    SegmentPool.recycle(segmentWritableSegment$okio);
                    return;
                }
                return;
            }
            i7 = this.blockSize;
        } while (i6 > i7);
        this.f0final = true;
        Buffer buffer2 = this.buffer;
        byte[] bArrDoFinal = this.cipher.doFinal(this.source.readByteArray());
        kotlin.jvm.internal.l.c(bArrDoFinal, "cipher.doFinal(source.readByteArray())");
        buffer2.write(bArrDoFinal);
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.closed = true;
        this.source.close();
    }

    public final Cipher getCipher() {
        return this.cipher;
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j6) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        kotlin.jvm.internal.l.d(buffer, "sink");
        if (!(j6 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (!(true ^ this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j6 == 0) {
            return 0L;
        }
        refill();
        return this.buffer.read(buffer, j6);
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.source.timeout();
    }
}
