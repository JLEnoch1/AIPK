package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;
import okio.internal._BufferKt;
import r4.a;
import r4.f;

/* JADX INFO: loaded from: classes.dex */
public final class Http2Reader implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final Logger logger;
    private final boolean client;
    private final ContinuationSource continuation;
    private final Hpack.Reader hpackReader;
    private final BufferedSource source;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final Logger getLogger() {
            return Http2Reader.logger;
        }

        public final int lengthWithoutPadding(int i6, int i7, int i8) throws IOException {
            if ((i7 & 8) != 0) {
                i6--;
            }
            if (i8 <= i6) {
                return i6 - i8;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i8 + " > remaining length " + i6);
        }
    }

    public static final class ContinuationSource implements Source {
        private int flags;
        private int left;
        private int length;
        private int padding;
        private final BufferedSource source;
        private int streamId;

        public ContinuationSource(BufferedSource bufferedSource) {
            l.d(bufferedSource, "source");
            this.source = bufferedSource;
        }

        private final void readContinuationHeader() throws IOException {
            int i6 = this.streamId;
            int medium = Util.readMedium(this.source);
            this.left = medium;
            this.length = medium;
            int iAnd = Util.and(this.source.readByte(), 255);
            this.flags = Util.and(this.source.readByte(), 255);
            Companion companion = Http2Reader.Companion;
            if (companion.getLogger().isLoggable(Level.FINE)) {
                companion.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, iAnd, this.flags));
            }
            int i7 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i7;
            if (iAnd == 9) {
                if (i7 != i6) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iAnd + " != TYPE_CONTINUATION");
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final int getStreamId() {
            return this.streamId;
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j6) throws IOException {
            l.d(buffer, "sink");
            while (true) {
                int i6 = this.left;
                if (i6 != 0) {
                    long j7 = this.source.read(buffer, Math.min(j6, i6));
                    if (j7 == -1) {
                        return -1L;
                    }
                    this.left -= (int) j7;
                    return j7;
                }
                this.source.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                readContinuationHeader();
            }
        }

        public final void setFlags(int i6) {
            this.flags = i6;
        }

        public final void setLeft(int i6) {
            this.left = i6;
        }

        public final void setLength(int i6) {
            this.length = i6;
        }

        public final void setPadding(int i6) {
            this.padding = i6;
        }

        public final void setStreamId(int i6) {
            this.streamId = i6;
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.source.timeout();
        }
    }

    public interface Handler {
        void ackSettings();

        void alternateService(int i6, String str, ByteString byteString, String str2, int i7, long j6);

        void data(boolean z5, int i6, BufferedSource bufferedSource, int i7);

        void goAway(int i6, ErrorCode errorCode, ByteString byteString);

        void headers(boolean z5, int i6, int i7, List<Header> list);

        void ping(boolean z5, int i6, int i7);

        void priority(int i6, int i7, int i8, boolean z5);

        void pushPromise(int i6, int i7, List<Header> list);

        void rstStream(int i6, ErrorCode errorCode);

        void settings(boolean z5, Settings settings);

        void windowUpdate(int i6, long j6);
    }

    static {
        Logger logger2 = Logger.getLogger(Http2.class.getName());
        l.c(logger2, "getLogger(Http2::class.java.name)");
        logger = logger2;
    }

    public Http2Reader(BufferedSource bufferedSource, boolean z5) {
        l.d(bufferedSource, "source");
        this.source = bufferedSource;
        this.client = z5;
        ContinuationSource continuationSource = new ContinuationSource(bufferedSource);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(continuationSource, _BufferKt.SEGMENTING_THRESHOLD, 0, 4, null);
    }

    private final void readData(Handler handler, int i6, int i7, int i8) throws IOException {
        if (i8 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z5 = (i7 & 1) != 0;
        if ((i7 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iAnd = (i7 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        handler.data(z5, i8, this.source, Companion.lengthWithoutPadding(i6, i7, iAnd));
        this.source.skip(iAnd);
    }

    private final void readGoAway(Handler handler, int i6, int i7, int i8) throws IOException {
        if (i6 < 8) {
            throw new IOException(l.i("TYPE_GOAWAY length < 8: ", Integer.valueOf(i6)));
        }
        if (i8 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i9 = this.source.readInt();
        int i10 = this.source.readInt();
        int i11 = i6 - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i10);
        if (errorCodeFromHttp2 == null) {
            throw new IOException(l.i("TYPE_GOAWAY unexpected error code: ", Integer.valueOf(i10)));
        }
        ByteString byteString = ByteString.EMPTY;
        if (i11 > 0) {
            byteString = this.source.readByteString(i11);
        }
        handler.goAway(i9, errorCodeFromHttp2, byteString);
    }

    private final List<Header> readHeaderBlock(int i6, int i7, int i8, int i9) throws IOException {
        this.continuation.setLeft(i6);
        ContinuationSource continuationSource = this.continuation;
        continuationSource.setLength(continuationSource.getLeft());
        this.continuation.setPadding(i7);
        this.continuation.setFlags(i8);
        this.continuation.setStreamId(i9);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private final void readHeaders(Handler handler, int i6, int i7, int i8) throws IOException {
        if (i8 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z5 = (i7 & 1) != 0;
        int iAnd = (i7 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        if ((i7 & 32) != 0) {
            readPriority(handler, i8);
            i6 -= 5;
        }
        handler.headers(z5, i8, -1, readHeaderBlock(Companion.lengthWithoutPadding(i6, i7, iAnd), iAnd, i7, i8));
    }

    private final void readPing(Handler handler, int i6, int i7, int i8) throws IOException {
        if (i6 != 8) {
            throw new IOException(l.i("TYPE_PING length != 8: ", Integer.valueOf(i6)));
        }
        if (i8 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        handler.ping((i7 & 1) != 0, this.source.readInt(), this.source.readInt());
    }

    private final void readPriority(Handler handler, int i6) {
        int i7 = this.source.readInt();
        handler.priority(i6, i7 & Integer.MAX_VALUE, Util.and(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & i7) != 0);
    }

    private final void readPushPromise(Handler handler, int i6, int i7, int i8) throws IOException {
        if (i8 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iAnd = (i7 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        handler.pushPromise(i8, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(Companion.lengthWithoutPadding(i6 - 4, i7, iAnd), iAnd, i7, i8));
    }

    private final void readRstStream(Handler handler, int i6, int i7, int i8) throws IOException {
        if (i6 != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i6 + " != 4");
        }
        if (i8 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i9 = this.source.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i9);
        if (errorCodeFromHttp2 == null) {
            throw new IOException(l.i("TYPE_RST_STREAM unexpected error code: ", Integer.valueOf(i9)));
        }
        handler.rstStream(i8, errorCodeFromHttp2);
    }

    private final void readSettings(Handler handler, int i6, int i7, int i8) throws IOException {
        int i9;
        if (i8 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i7 & 1) != 0) {
            if (i6 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            handler.ackSettings();
            return;
        }
        if (i6 % 6 != 0) {
            throw new IOException(l.i("TYPE_SETTINGS length % 6 != 0: ", Integer.valueOf(i6)));
        }
        Settings settings = new Settings();
        a aVarF = f.f(f.g(0, i6), 6);
        int iA = aVarF.a();
        int iB = aVarF.b();
        int iC = aVarF.c();
        if ((iC > 0 && iA <= iB) || (iC < 0 && iB <= iA)) {
            while (true) {
                int i10 = iA + iC;
                int iAnd = Util.and(this.source.readShort(), Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                i9 = this.source.readInt();
                if (iAnd != 2) {
                    if (iAnd == 3) {
                        iAnd = 4;
                    } else if (iAnd != 4) {
                        if (iAnd == 5 && (i9 < 16384 || i9 > 16777215)) {
                            break;
                        }
                    } else {
                        if (i9 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iAnd = 7;
                    }
                } else if (i9 != 0 && i9 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                settings.set(iAnd, i9);
                if (iA == iB) {
                    break;
                } else {
                    iA = i10;
                }
            }
            throw new IOException(l.i("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", Integer.valueOf(i9)));
        }
        handler.settings(false, settings);
    }

    private final void readWindowUpdate(Handler handler, int i6, int i7, int i8) throws IOException {
        if (i6 != 4) {
            throw new IOException(l.i("TYPE_WINDOW_UPDATE length !=4: ", Integer.valueOf(i6)));
        }
        long jAnd = Util.and(this.source.readInt(), 2147483647L);
        if (jAnd == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        handler.windowUpdate(i8, jAnd);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.source.close();
    }

    public final boolean nextFrame(boolean z5, Handler handler) throws IOException {
        l.d(handler, "handler");
        try {
            this.source.require(9L);
            int medium = Util.readMedium(this.source);
            if (medium > 16384) {
                throw new IOException(l.i("FRAME_SIZE_ERROR: ", Integer.valueOf(medium)));
            }
            int iAnd = Util.and(this.source.readByte(), 255);
            int iAnd2 = Util.and(this.source.readByte(), 255);
            int i6 = this.source.readInt() & Integer.MAX_VALUE;
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Http2.INSTANCE.frameLog(true, i6, medium, iAnd, iAnd2));
            }
            if (z5 && iAnd != 4) {
                throw new IOException(l.i("Expected a SETTINGS frame but was ", Http2.INSTANCE.formattedType$okhttp(iAnd)));
            }
            switch (iAnd) {
                case 0:
                    readData(handler, medium, iAnd2, i6);
                    return true;
                case 1:
                    readHeaders(handler, medium, iAnd2, i6);
                    return true;
                case 2:
                    readPriority(handler, medium, iAnd2, i6);
                    return true;
                case 3:
                    readRstStream(handler, medium, iAnd2, i6);
                    return true;
                case 4:
                    readSettings(handler, medium, iAnd2, i6);
                    return true;
                case 5:
                    readPushPromise(handler, medium, iAnd2, i6);
                    return true;
                case 6:
                    readPing(handler, medium, iAnd2, i6);
                    return true;
                case 7:
                    readGoAway(handler, medium, iAnd2, i6);
                    return true;
                case 8:
                    readWindowUpdate(handler, medium, iAnd2, i6);
                    return true;
                default:
                    this.source.skip(medium);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void readConnectionPreface(Handler handler) throws IOException {
        l.d(handler, "handler");
        if (this.client) {
            if (!nextFrame(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        BufferedSource bufferedSource = this.source;
        ByteString byteString = Http2.CONNECTION_PREFACE;
        ByteString byteString2 = bufferedSource.readByteString(byteString.size());
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Util.format(l.i("<< CONNECTION ", byteString2.hex()), new Object[0]));
        }
        if (!l.a(byteString, byteString2)) {
            throw new IOException(l.i("Expected a connection header but was ", byteString2.utf8()));
        }
    }

    private final void readPriority(Handler handler, int i6, int i7, int i8) throws IOException {
        if (i6 == 5) {
            if (i8 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            readPriority(handler, i8);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i6 + " != 5");
        }
    }
}
