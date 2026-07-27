package defpackage;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
public final class hq0 extends InputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("POOL")
    private static final Queue<hq0> f21967c = o54.f(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f21968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOException f21969b;

    hq0() {
    }

    @NonNull
    public static hq0 m(@NonNull InputStream inputStream) {
        hq0 hq0VarPoll;
        Queue<hq0> queue = f21967c;
        synchronized (queue) {
            hq0VarPoll = queue.poll();
        }
        if (hq0VarPoll == null) {
            hq0VarPoll = new hq0();
        }
        hq0VarPoll.r(inputStream);
        return hq0VarPoll;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f21968a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f21968a.close();
    }

    @Nullable
    public IOException h() {
        return this.f21969b;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.f21968a.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f21968a.markSupported();
    }

    public void q() {
        this.f21969b = null;
        this.f21968a = null;
        Queue<hq0> queue = f21967c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    void r(@NonNull InputStream inputStream) {
        this.f21968a = inputStream;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f21968a.read();
        } catch (IOException e) {
            this.f21969b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f21968a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return this.f21968a.skip(j);
        } catch (IOException e) {
            this.f21969b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f21968a.read(bArr);
        } catch (IOException e) {
            this.f21969b = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.f21968a.read(bArr, i, i2);
        } catch (IOException e) {
            this.f21969b = e;
            throw e;
        }
    }
}
