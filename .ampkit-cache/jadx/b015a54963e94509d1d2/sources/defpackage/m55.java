package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class m55 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaCodec f24100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BlockingQueue<byte[]> f24101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z25 f24102c;
    public final zo4 d;
    public MediaCodec.BufferInfo e;
    public final AtomicBoolean f;
    public final a g;
    public final int h;

    public interface a {
        void a();

        void a(MediaCodec mediaCodec);

        void b();

        void b(MediaCodec mediaCodec, byte[] bArr, int i);

        void c(MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer);
    }

    public m55(MediaCodec mediaCodec, z25 z25Var, zo4 zo4Var, a aVar) {
        this(mediaCodec, z25Var, zo4Var, aVar, 10000);
    }

    public final void a(byte[] bArr) {
        int iDequeueInputBuffer = this.f24100a.dequeueInputBuffer(-1L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer inputBuffer = this.f24100a.getInputBuffer(iDequeueInputBuffer);
            inputBuffer.clear();
            inputBuffer.put(bArr, 0, bArr.length);
            this.g.b(this.f24100a, bArr, iDequeueInputBuffer);
        }
        while (true) {
            int iDequeueOutputBuffer = this.f24100a.dequeueOutputBuffer(this.e, this.h);
            if (iDequeueOutputBuffer == -1) {
                return;
            }
            if (iDequeueOutputBuffer == -2) {
                this.g.a(this.f24100a);
            } else if (iDequeueOutputBuffer != -3) {
                this.g.c(this.e, this.f24100a.getOutputBuffer(iDequeueOutputBuffer));
                this.f24100a.releaseOutputBuffer(iDequeueOutputBuffer, false);
            }
        }
    }

    public void b(byte[] bArr, int i) {
        byte[] bArrRemove;
        if (this.f.get()) {
            z25 z25Var = this.f24102c;
            synchronized (z25Var) {
                bArrRemove = z25Var.f28606c.isEmpty() ? new byte[z25Var.f28604a] : z25Var.f28606c.remove();
            }
            this.d.a(bArr, bArrRemove, i);
            this.f24101b.add(bArrRemove);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        MediaCodec mediaCodec;
        byte[] bArrTake;
        this.e = new MediaCodec.BufferInfo();
        this.g.a();
        while (this.f.get()) {
            try {
                bArrTake = this.f24101b.take();
            } catch (InterruptedException unused) {
                if (!this.f.get()) {
                    this.f24101b.clear();
                    this.f24102c.f28606c.clear();
                    mediaCodec = this.f24100a;
                    if (mediaCodec != null) {
                    }
                    this.g.b();
                }
            }
            if (bArrTake == null || bArrTake.length == 0) {
                break;
            }
            a(bArrTake);
            z25 z25Var = this.f24102c;
            synchronized (z25Var) {
                if (bArrTake.length == z25Var.f28604a && z25Var.f28606c.size() < z25Var.f28605b) {
                    z25Var.f28606c.add(bArrTake);
                }
            }
        }
        this.f24101b.clear();
        this.f24102c.f28606c.clear();
        mediaCodec = this.f24100a;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.f24100a.release();
        }
        this.g.b();
    }

    public m55(MediaCodec mediaCodec, z25 z25Var, zo4 zo4Var, a aVar, int i) {
        this.f24101b = new LinkedBlockingDeque();
        this.f = new AtomicBoolean(false);
        this.f24100a = mediaCodec;
        this.f24102c = z25Var;
        this.d = zo4Var;
        this.g = aVar;
        this.h = i;
    }
}
