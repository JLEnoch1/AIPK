package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import defpackage.d20;
import defpackage.j03;
import defpackage.mf;
import defpackage.p54;
import defpackage.t50;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(23)
class c {

    @GuardedBy("MESSAGE_PARAMS_INSTANCE_POOL")
    private static final ArrayDeque<b> g = new ArrayDeque<>();
    private static final Object h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f9532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f9533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f9534c;
    private final AtomicReference<RuntimeException> d;
    private final d20 e;
    private boolean f;

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            c.this.f(message);
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9538c;
        public final MediaCodec.CryptoInfo d = new MediaCodec.CryptoInfo();
        public long e;
        public int f;

        b() {
        }

        public void a(int i, int i2, int i3, long j, int i4) {
            this.f9536a = i;
            this.f9537b = i2;
            this.f9538c = i3;
            this.e = j;
            this.f = i4;
        }
    }

    public c(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new d20());
    }

    private void b() throws InterruptedException {
        this.e.c();
        ((Handler) mf.e(this.f9534c)).obtainMessage(2).sendToTarget();
        this.e.a();
    }

    private static void c(t50 t50Var, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = t50Var.f;
        cryptoInfo.numBytesOfClearData = e(t50Var.d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = e(t50Var.e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) mf.e(d(t50Var.f26391b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) mf.e(d(t50Var.f26390a, cryptoInfo.iv));
        cryptoInfo.mode = t50Var.f26392c;
        if (p54.f25124a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(t50Var.g, t50Var.h));
        }
    }

    @Nullable
    private static byte[] d(@Nullable byte[] bArr, @Nullable byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    @Nullable
    private static int[] e(@Nullable int[] iArr, @Nullable int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Message message) {
        b bVar;
        int i = message.what;
        if (i == 0) {
            bVar = (b) message.obj;
            g(bVar.f9536a, bVar.f9537b, bVar.f9538c, bVar.e, bVar.f);
        } else if (i != 1) {
            bVar = null;
            if (i != 2) {
                j03.a(this.d, null, new IllegalStateException(String.valueOf(message.what)));
            } else {
                this.e.e();
            }
        } else {
            bVar = (b) message.obj;
            h(bVar.f9536a, bVar.f9537b, bVar.d, bVar.e, bVar.f);
        }
        if (bVar != null) {
            o(bVar);
        }
    }

    private void g(int i, int i2, int i3, long j, int i4) {
        try {
            this.f9532a.queueInputBuffer(i, i2, i3, j, i4);
        } catch (RuntimeException e) {
            j03.a(this.d, null, e);
        }
    }

    private void h(int i, int i2, MediaCodec.CryptoInfo cryptoInfo, long j, int i3) {
        try {
            synchronized (h) {
                this.f9532a.queueSecureInputBuffer(i, i2, cryptoInfo, j, i3);
            }
        } catch (RuntimeException e) {
            j03.a(this.d, null, e);
        }
    }

    private void j() throws InterruptedException {
        ((Handler) mf.e(this.f9534c)).removeCallbacksAndMessages(null);
        b();
    }

    private static b k() {
        ArrayDeque<b> arrayDeque = g;
        synchronized (arrayDeque) {
            if (arrayDeque.isEmpty()) {
                return new b();
            }
            return arrayDeque.removeFirst();
        }
    }

    private static void o(b bVar) {
        ArrayDeque<b> arrayDeque = g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    public void i() {
        if (this.f) {
            try {
                j();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e);
            }
        }
    }

    public void l() {
        RuntimeException andSet = this.d.getAndSet(null);
        if (andSet != null) {
            throw andSet;
        }
    }

    public void m(int i, int i2, int i3, long j, int i4) {
        l();
        b bVarK = k();
        bVarK.a(i, i2, i3, j, i4);
        ((Handler) p54.j(this.f9534c)).obtainMessage(0, bVarK).sendToTarget();
    }

    public void n(int i, int i2, t50 t50Var, long j, int i3) {
        l();
        b bVarK = k();
        bVarK.a(i, i2, 0, j, i3);
        c(t50Var, bVarK.d);
        ((Handler) p54.j(this.f9534c)).obtainMessage(1, bVarK).sendToTarget();
    }

    public void p() {
        if (this.f) {
            i();
            this.f9533b.quit();
        }
        this.f = false;
    }

    public void q() {
        if (this.f) {
            return;
        }
        this.f9533b.start();
        this.f9534c = new a(this.f9533b.getLooper());
        this.f = true;
    }

    public void r() throws InterruptedException {
        b();
    }

    @VisibleForTesting
    c(MediaCodec mediaCodec, HandlerThread handlerThread, d20 d20Var) {
        this.f9532a = mediaCodec;
        this.f9533b = handlerThread;
        this.e = d20Var;
        this.d = new AtomicReference<>();
    }
}
