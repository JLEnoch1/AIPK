package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.util.s0;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
class d implements k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ArrayDeque f3958h = new ArrayDeque();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Object f3959i = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f3960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f3961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f3962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f3963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.f f3964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f3965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3966g;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            d.this.i(message);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3970c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f3971d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3972e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3973f;

        b() {
        }

        public void a(int i6, int i7, int i8, long j6, int i9) {
            this.f3968a = i6;
            this.f3969b = i7;
            this.f3970c = i8;
            this.f3972e = j6;
            this.f3973f = i9;
        }
    }

    public d(MediaCodec mediaCodec, int i6) {
        this(mediaCodec, new HandlerThread(h(i6)), new com.google.android.exoplayer2.util.f());
    }

    private static void e(com.google.android.exoplayer2.decoder.b bVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = bVar.f3709f;
        cryptoInfo.numBytesOfClearData = g(bVar.f3707d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = g(bVar.f3708e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) com.google.android.exoplayer2.util.a.e(f(bVar.f3705b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) com.google.android.exoplayer2.util.a.e(f(bVar.f3704a, cryptoInfo.iv));
        cryptoInfo.mode = bVar.f3706c;
        if (s0.f4801a >= 24) {
            com.google.android.exoplayer2.decoder.f.a();
            cryptoInfo.setPattern(com.google.android.exoplayer2.decoder.e.a(bVar.f3710g, bVar.f3711h));
        }
    }

    private static byte[] f(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int[] g(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    private static String h(int i6) {
        String str;
        StringBuilder sb = new StringBuilder("ExoPlayer:MediaCodecBufferEnqueuer:");
        if (i6 == 1) {
            str = "Audio";
        } else if (i6 == 2) {
            str = "Video";
        } else {
            sb.append("Unknown(");
            sb.append(i6);
            str = ")";
        }
        sb.append(str);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Message message) {
        b bVar;
        int i6 = message.what;
        if (i6 == 0) {
            bVar = (b) message.obj;
            j(bVar.f3968a, bVar.f3969b, bVar.f3970c, bVar.f3972e, bVar.f3973f);
        } else if (i6 != 1) {
            if (i6 != 2) {
                q(new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.f3964e.d();
            }
            bVar = null;
        } else {
            bVar = (b) message.obj;
            k(bVar.f3968a, bVar.f3969b, bVar.f3971d, bVar.f3972e, bVar.f3973f);
        }
        if (bVar != null) {
            p(bVar);
        }
    }

    private void j(int i6, int i7, int i8, long j6, int i9) {
        try {
            this.f3960a.queueInputBuffer(i6, i7, i8, j6, i9);
        } catch (RuntimeException e6) {
            q(e6);
        }
    }

    private void k(int i6, int i7, MediaCodec.CryptoInfo cryptoInfo, long j6, int i8) {
        try {
            if (!this.f3965f) {
                this.f3960a.queueSecureInputBuffer(i6, i7, cryptoInfo, j6, i8);
                return;
            }
            synchronized (f3959i) {
                this.f3960a.queueSecureInputBuffer(i6, i7, cryptoInfo, j6, i8);
            }
        } catch (RuntimeException e6) {
            q(e6);
        }
    }

    private void l() {
        Handler handler = (Handler) s0.j(this.f3962c);
        handler.removeCallbacksAndMessages(null);
        this.f3964e.b();
        handler.obtainMessage(2).sendToTarget();
        this.f3964e.a();
        n();
    }

    private static b m() {
        ArrayDeque arrayDeque = f3958h;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new b();
            }
            return (b) arrayDeque.removeFirst();
        }
    }

    private void n() {
        RuntimeException runtimeException = (RuntimeException) this.f3963d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    private static boolean o() {
        String strS0 = s0.S0(s0.f4803c);
        return strS0.contains("samsung") || strS0.contains("motorola");
    }

    private static void p(b bVar) {
        ArrayDeque arrayDeque = f3958h;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void a() {
        if (this.f3966g) {
            flush();
            this.f3961b.quit();
        }
        this.f3966g = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void b(int i6, int i7, com.google.android.exoplayer2.decoder.b bVar, long j6, int i8) {
        n();
        b bVarM = m();
        bVarM.a(i6, i7, 0, j6, i8);
        e(bVar, bVarM.f3971d);
        ((Handler) s0.j(this.f3962c)).obtainMessage(1, bVarM).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void c(int i6, int i7, int i8, long j6, int i9) {
        n();
        b bVarM = m();
        bVarM.a(i6, i7, i8, j6, i9);
        ((Handler) s0.j(this.f3962c)).obtainMessage(0, bVarM).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void flush() {
        if (this.f3966g) {
            try {
                l();
            } catch (InterruptedException e6) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e6);
            }
        }
    }

    void q(RuntimeException runtimeException) {
        this.f3963d.set(runtimeException);
    }

    @Override // com.google.android.exoplayer2.mediacodec.k
    public void start() {
        if (this.f3966g) {
            return;
        }
        this.f3961b.start();
        this.f3962c = new a(this.f3961b.getLooper());
        this.f3966g = true;
    }

    d(MediaCodec mediaCodec, HandlerThread handlerThread, com.google.android.exoplayer2.util.f fVar) {
        this.f3960a = mediaCodec;
        this.f3961b = handlerThread;
        this.f3964e = fVar;
        this.f3963d = new AtomicReference();
        this.f3965f = o();
    }
}
