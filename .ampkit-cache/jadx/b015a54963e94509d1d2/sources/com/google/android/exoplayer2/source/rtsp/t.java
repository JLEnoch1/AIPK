package com.google.android.exoplayer2.source.rtsp;

import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import defpackage.iw;
import defpackage.mf;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements Closeable {
    public static final Charset g = iw.f22876c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f9950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Loader f9951b = new Loader("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Integer, b> f9952c = Collections.synchronizedMap(new HashMap());
    private g d;
    private Socket e;
    private volatile boolean f;

    public interface b {
        void h(byte[] bArr);
    }

    private final class c implements Loader.b<f> {
        private c() {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void i(f fVar, long j, long j2, boolean z) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void k(f fVar, long j, long j2) {
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Loader.c o(f fVar, long j, long j2, IOException iOException, int i) {
            if (!t.this.f) {
                t.this.f9950a.a(iOException);
            }
            return Loader.f;
        }
    }

    public interface d {
        void a(Exception exc);

        void b(List<String> list, Exception exc);

        void c(List<String> list);
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f9954a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9955b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f9956c;

        private ImmutableList<String> a(byte[] bArr) {
            mf.g(this.f9955b == 3);
            if (bArr.length <= 0 || bArr[bArr.length - 1] != 10) {
                throw new IllegalArgumentException("Message body is empty or does not end with a LF.");
            }
            this.f9954a.add((bArr.length <= 1 || bArr[bArr.length + (-2)] != 13) ? new String(bArr, 0, bArr.length - 1, t.g) : new String(bArr, 0, bArr.length - 2, t.g));
            ImmutableList<String> immutableListCopyOf = ImmutableList.copyOf((Collection) this.f9954a);
            e();
            return immutableListCopyOf;
        }

        @Nullable
        private ImmutableList<String> b(byte[] bArr) throws ParserException {
            mf.a(bArr.length >= 2 && bArr[bArr.length - 2] == 13 && bArr[bArr.length - 1] == 10);
            String str = new String(bArr, 0, bArr.length - 2, t.g);
            this.f9954a.add(str);
            int i = this.f9955b;
            if (i == 1) {
                if (!v.e(str)) {
                    return null;
                }
                this.f9955b = 2;
                return null;
            }
            if (i != 2) {
                throw new IllegalStateException();
            }
            long jF = v.f(str);
            if (jF != -1) {
                this.f9956c = jF;
            }
            if (!str.isEmpty()) {
                return null;
            }
            if (this.f9956c > 0) {
                this.f9955b = 3;
                return null;
            }
            ImmutableList<String> immutableListCopyOf = ImmutableList.copyOf((Collection) this.f9954a);
            e();
            return immutableListCopyOf;
        }

        private static byte[] d(byte b2, DataInputStream dataInputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = {b2, dataInputStream.readByte()};
            byteArrayOutputStream.write(bArr);
            while (true) {
                if (bArr[0] == 13 && bArr[1] == 10) {
                    return byteArrayOutputStream.toByteArray();
                }
                bArr[0] = bArr[1];
                byte b3 = dataInputStream.readByte();
                bArr[1] = b3;
                byteArrayOutputStream.write(b3);
            }
        }

        private void e() {
            this.f9954a.clear();
            this.f9955b = 1;
            this.f9956c = 0L;
        }

        public ImmutableList<String> c(byte b2, DataInputStream dataInputStream) throws IOException {
            ImmutableList<String> immutableListB = b(d(b2, dataInputStream));
            while (immutableListB == null) {
                if (this.f9955b == 3) {
                    long j = this.f9956c;
                    if (j <= 0) {
                        throw new IllegalStateException("Expects a greater than zero Content-Length.");
                    }
                    int iD = Ints.d(j);
                    mf.g(iD != -1);
                    byte[] bArr = new byte[iD];
                    dataInputStream.readFully(bArr, 0, iD);
                    immutableListB = a(bArr);
                } else {
                    immutableListB = b(d(dataInputStream.readByte(), dataInputStream));
                }
            }
            return immutableListB;
        }
    }

    private final class f implements Loader.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DataInputStream f9957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f9958b = new e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile boolean f9959c;

        public f(InputStream inputStream) {
            this.f9957a = new DataInputStream(inputStream);
        }

        private void b() throws IOException {
            int unsignedByte = this.f9957a.readUnsignedByte();
            int unsignedShort = this.f9957a.readUnsignedShort();
            byte[] bArr = new byte[unsignedShort];
            this.f9957a.readFully(bArr, 0, unsignedShort);
            b bVar = (b) t.this.f9952c.get(Integer.valueOf(unsignedByte));
            if (bVar == null || t.this.f) {
                return;
            }
            bVar.h(bArr);
        }

        private void d(byte b2) throws IOException {
            if (t.this.f) {
                return;
            }
            t.this.f9950a.c(this.f9958b.c(b2, this.f9957a));
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void a() throws IOException {
            while (!this.f9959c) {
                byte b2 = this.f9957a.readByte();
                if (b2 == 36) {
                    b();
                } else {
                    d(b2);
                }
            }
        }

        @Override // com.google.android.exoplayer2.upstream.Loader.e
        public void c() {
            this.f9959c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class g implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutputStream f9960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f9961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f9962c;

        public g(OutputStream outputStream) {
            this.f9960a = outputStream;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
            this.f9961b = handlerThread;
            handlerThread.start();
            this.f9962c = new Handler(handlerThread.getLooper());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(byte[] bArr, List list) {
            try {
                this.f9960a.write(bArr);
            } catch (Exception e) {
                if (t.this.f) {
                    return;
                }
                t.this.f9950a.b(list, e);
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Handler handler = this.f9962c;
            final HandlerThread handlerThread = this.f9961b;
            Objects.requireNonNull(handlerThread);
            handler.post(new Runnable() { // from class: ca3
                @Override // java.lang.Runnable
                public final void run() {
                    handlerThread.quit();
                }
            });
            try {
                this.f9961b.join();
            } catch (InterruptedException unused) {
                this.f9961b.interrupt();
            }
        }

        public void g(final List<String> list) {
            final byte[] bArrA = v.a(list);
            this.f9962c.post(new Runnable() { // from class: com.google.android.exoplayer2.source.rtsp.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9963a.d(bArrA, list);
                }
            });
        }
    }

    public t(d dVar) {
        this.f9950a = dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f) {
            return;
        }
        try {
            g gVar = this.d;
            if (gVar != null) {
                gVar.close();
            }
            this.f9951b.l();
            Socket socket = this.e;
            if (socket != null) {
                socket.close();
            }
        } finally {
            this.f = true;
        }
    }

    public void h(Socket socket) throws IOException {
        this.e = socket;
        this.d = new g(socket.getOutputStream());
        this.f9951b.n(new f(socket.getInputStream()), new c(), 0);
    }

    public void m(int i, b bVar) {
        this.f9952c.put(Integer.valueOf(i), bVar);
    }

    public void q(List<String> list) {
        mf.i(this.d);
        this.d.g(list);
    }
}
