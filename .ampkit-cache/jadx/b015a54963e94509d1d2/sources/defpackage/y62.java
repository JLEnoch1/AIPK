package defpackage;

import com.facebook.common.memory.PooledByteBuffer;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class y62 implements PooledByteBuffer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f28310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy
    yx<w62> f28311b;

    public y62(yx<w62> yxVar, int i) {
        kz2.g(yxVar);
        kz2.b(i >= 0 && i <= yxVar.A().getSize());
        this.f28311b = yxVar.clone();
        this.f28310a = i;
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized int a(int i, byte[] bArr, int i2, int i3) {
        h();
        kz2.b(i + i3 <= this.f28310a);
        return this.f28311b.A().a(i, bArr, i2, i3);
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized byte c(int i) {
        h();
        boolean z = true;
        kz2.b(i >= 0);
        if (i >= this.f28310a) {
            z = false;
        }
        kz2.b(z);
        return this.f28311b.A().c(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        yx.w(this.f28311b);
        this.f28311b = null;
    }

    synchronized void h() {
        if (isClosed()) {
            throw new PooledByteBuffer.ClosedException();
        }
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized boolean isClosed() {
        return !yx.F(this.f28311b);
    }

    @Override // com.facebook.common.memory.PooledByteBuffer
    public synchronized int size() {
        h();
        return this.f28310a;
    }
}
