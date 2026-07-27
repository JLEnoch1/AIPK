package com.efs.sdk.memleaksdk.monitor.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.location.LocationRequestCompat;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
final class q implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f8818a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f8819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f8820c;

    q(v vVar) {
        if (vVar == null) {
            throw new NullPointerException("source == null");
        }
        this.f8819b = vVar;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public String a(long j) throws IOException {
        d(j);
        return this.f8818a.a(j);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.v
    public long b(l lVar, long j) throws IOException {
        if (lVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.f8820c) {
            throw new IllegalStateException("closed");
        }
        l lVar2 = this.f8818a;
        if (lVar2.f8811b == 0 && this.f8819b.b(lVar2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.f8818a.b(lVar, Math.min(j, this.f8818a.f8811b));
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public byte c() throws IOException {
        d(1L);
        return this.f8818a.c();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.v, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        if (this.f8820c) {
            return;
        }
        this.f8820c = true;
        this.f8819b.close();
        this.f8818a.g();
    }

    public void d(long j) throws IOException {
        if (!e(j)) {
            throw new EOFException();
        }
    }

    public boolean e(long j) throws IOException {
        l lVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.f8820c) {
            throw new IllegalStateException("closed");
        }
        do {
            lVar = this.f8818a;
            if (lVar.f8811b >= j) {
                return true;
            }
        } while (this.f8819b.b(lVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public long f() throws IOException {
        d(8L);
        return this.f8818a.f();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f8820c;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        l lVar = this.f8818a;
        if (lVar.f8811b == 0 && this.f8819b.b(lVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.f8818a.read(byteBuffer);
    }

    public String toString() {
        return "buffer(" + this.f8819b + ")";
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public short d() throws IOException {
        d(2L);
        return this.f8818a.d();
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public String a(long j, Charset charset) throws IOException {
        d(j);
        if (charset != null) {
            return this.f8818a.a(j, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public void c(long j) throws IOException {
        if (this.f8820c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            l lVar = this.f8818a;
            if (lVar.f8811b == 0 && this.f8819b.b(lVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.f8818a.a());
            this.f8818a.c(jMin);
            j -= jMin;
        }
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public long a(byte b2) throws IOException {
        return a(b2, 0L, LocationRequestCompat.PASSIVE_INTERVAL);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public int e() throws IOException {
        d(4L);
        return this.f8818a.e();
    }

    public long a(byte b2, long j, long j2) throws IOException {
        if (this.f8820c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long jA = this.f8818a.a(b2, j, j2);
            if (jA != -1) {
                return jA;
            }
            l lVar = this.f8818a;
            long j3 = lVar.f8811b;
            if (j3 >= j2 || this.f8819b.b(lVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public boolean b() throws IOException {
        if (this.f8820c) {
            throw new IllegalStateException("closed");
        }
        return this.f8818a.b() && this.f8819b.b(this.f8818a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public byte[] b(long j) throws IOException {
        d(j);
        return this.f8818a.b(j);
    }
}
