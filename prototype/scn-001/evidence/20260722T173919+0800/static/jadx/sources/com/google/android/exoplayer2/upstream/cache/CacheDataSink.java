package com.google.android.exoplayer2.upstream.cache;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.upstream.cache.Cache;
import defpackage.mf;
import defpackage.p54;
import defpackage.v70;
import defpackage.yy1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class CacheDataSink implements v70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f10146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10148c;

    @Nullable
    private com.google.android.exoplayer2.upstream.a d;
    private long e;

    @Nullable
    private File f;

    @Nullable
    private OutputStream g;
    private long h;
    private long i;
    private g j;

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    public CacheDataSink(Cache cache, long j) {
        this(cache, j, 20480);
    }

    private void b() throws IOException {
        OutputStream outputStream = this.g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            p54.n(this.g);
            this.g = null;
            File file = (File) p54.j(this.f);
            this.f = null;
            this.f10146a.g(file, this.h);
        } catch (Throwable th) {
            p54.n(this.g);
            this.g = null;
            File file2 = (File) p54.j(this.f);
            this.f = null;
            file2.delete();
            throw th;
        }
    }

    private void c(com.google.android.exoplayer2.upstream.a aVar) throws IOException {
        long j = aVar.h;
        this.f = this.f10146a.a((String) p54.j(aVar.i), aVar.g + this.i, j != -1 ? Math.min(j - this.i, this.e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f);
        if (this.f10148c > 0) {
            g gVar = this.j;
            if (gVar == null) {
                this.j = new g(fileOutputStream, this.f10148c);
            } else {
                gVar.b(fileOutputStream);
            }
            this.g = this.j;
        } else {
            this.g = fileOutputStream;
        }
        this.h = 0L;
    }

    @Override // defpackage.v70
    public void a(com.google.android.exoplayer2.upstream.a aVar) throws CacheDataSinkException {
        mf.e(aVar.i);
        if (aVar.h == -1 && aVar.d(2)) {
            this.d = null;
            return;
        }
        this.d = aVar;
        this.e = aVar.d(4) ? this.f10147b : LocationRequestCompat.PASSIVE_INTERVAL;
        this.i = 0L;
        try {
            c(aVar);
        } catch (IOException e) {
            throw new CacheDataSinkException(e);
        }
    }

    @Override // defpackage.v70
    public void close() throws CacheDataSinkException {
        if (this.d == null) {
            return;
        }
        try {
            b();
        } catch (IOException e) {
            throw new CacheDataSinkException(e);
        }
    }

    @Override // defpackage.v70
    public void write(byte[] bArr, int i, int i2) throws CacheDataSinkException {
        com.google.android.exoplayer2.upstream.a aVar = this.d;
        if (aVar == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.h == this.e) {
                    b();
                    c(aVar);
                }
                int iMin = (int) Math.min(i2 - i3, this.e - this.h);
                ((OutputStream) p54.j(this.g)).write(bArr, i + i3, iMin);
                i3 += iMin;
                long j = iMin;
                this.h += j;
                this.i += j;
            } catch (IOException e) {
                throw new CacheDataSinkException(e);
            }
        }
    }

    public CacheDataSink(Cache cache, long j, int i) {
        mf.h(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j != -1 && j < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) {
            yy1.i("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f10146a = (Cache) mf.e(cache);
        this.f10147b = j == -1 ? LocationRequestCompat.PASSIVE_INTERVAL : j;
        this.f10148c = i;
    }
}
