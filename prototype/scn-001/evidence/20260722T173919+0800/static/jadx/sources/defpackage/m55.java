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
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r4 = this;
            android.media.MediaCodec$BufferInfo r0 = new android.media.MediaCodec$BufferInfo
            r0.<init>()
            r4.e = r0
            m55$a r0 = r4.g
            r0.a()
        Lc:
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.f
            boolean r0 = r0.get()
            if (r0 == 0) goto L4a
            java.util.concurrent.BlockingQueue<byte[]> r0 = r4.f24101b     // Catch: java.lang.InterruptedException -> L41
            java.lang.Object r0 = r0.take()     // Catch: java.lang.InterruptedException -> L41
            byte[] r0 = (byte[]) r0     // Catch: java.lang.InterruptedException -> L41
            if (r0 == 0) goto L4a
            int r1 = r0.length     // Catch: java.lang.InterruptedException -> L41
            if (r1 != 0) goto L22
            goto L4a
        L22:
            r4.a(r0)     // Catch: java.lang.InterruptedException -> L41
            z25 r1 = r4.f24102c     // Catch: java.lang.InterruptedException -> L41
            monitor-enter(r1)     // Catch: java.lang.InterruptedException -> L41
            int r2 = r0.length     // Catch: java.lang.Throwable -> L3e
            int r3 = r1.f28604a     // Catch: java.lang.Throwable -> L3e
            if (r2 != r3) goto L3c
            java.util.LinkedList<byte[]> r2 = r1.f28606c     // Catch: java.lang.Throwable -> L3e
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L3e
            int r3 = r1.f28605b     // Catch: java.lang.Throwable -> L3e
            if (r2 >= r3) goto L3c
            java.util.LinkedList<byte[]> r2 = r1.f28606c     // Catch: java.lang.Throwable -> L3e
            r2.add(r0)     // Catch: java.lang.Throwable -> L3e
        L3c:
            monitor-exit(r1)     // Catch: java.lang.InterruptedException -> L41
            goto Lc
        L3e:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.InterruptedException -> L41
            throw r0     // Catch: java.lang.InterruptedException -> L41
        L41:
            java.util.concurrent.atomic.AtomicBoolean r0 = r4.f
            boolean r0 = r0.get()
            if (r0 != 0) goto Lc
        L4a:
            java.util.concurrent.BlockingQueue<byte[]> r0 = r4.f24101b
            r0.clear()
            z25 r0 = r4.f24102c
            java.util.LinkedList<byte[]> r0 = r0.f28606c
            r0.clear()
            android.media.MediaCodec r0 = r4.f24100a
            if (r0 == 0) goto L62
            r0.stop()
            android.media.MediaCodec r0 = r4.f24100a
            r0.release()
        L62:
            m55$a r0 = r4.g
            r0.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m55.run():void");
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
