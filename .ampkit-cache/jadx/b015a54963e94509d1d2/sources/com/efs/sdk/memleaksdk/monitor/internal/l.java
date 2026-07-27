package com.efs.sdk.memleaksdk.monitor.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.location.LocationRequestCompat;
import com.facebook.stetho.dumpapp.Framer;
import io.flutter.embedding.android.KeyboardMap;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements m, n, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f8809c = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    r f8810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f8811b;

    public long a() {
        return this.f8811b;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public boolean b() {
        return this.f8811b == 0;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public byte c() {
        long j = this.f8811b;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        r rVar = this.f8810a;
        int i = rVar.f8822b;
        int i2 = rVar.f8823c;
        int i3 = i + 1;
        byte b2 = rVar.f8821a[i];
        this.f8811b = j - 1;
        if (i3 == i2) {
            this.f8810a = rVar.b();
            s.a(rVar);
        } else {
            rVar.f8822b = i3;
        }
        return b2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, com.efs.sdk.memleaksdk.monitor.internal.v
    public void close() {
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public short d() {
        long j = this.f8811b;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.f8811b);
        }
        r rVar = this.f8810a;
        int i = rVar.f8822b;
        int i2 = rVar.f8823c;
        if (i2 - i < 2) {
            return (short) (((c() & 255) << 8) | (c() & 255));
        }
        byte[] bArr = rVar.f8821a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
        this.f8811b = j - 2;
        if (i4 == i2) {
            this.f8810a = rVar.b();
            s.a(rVar);
        } else {
            rVar.f8822b = i4;
        }
        return (short) i5;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public int e() {
        long j = this.f8811b;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.f8811b);
        }
        r rVar = this.f8810a;
        int i = rVar.f8822b;
        int i2 = rVar.f8823c;
        if (i2 - i < 4) {
            return ((c() & 255) << 24) | ((c() & 255) << 16) | ((c() & 255) << 8) | (c() & 255);
        }
        byte[] bArr = rVar.f8821a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & 255) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & 255);
        this.f8811b = j - 4;
        if (i8 == i2) {
            this.f8810a = rVar.b();
            s.a(rVar);
        } else {
            rVar.f8822b = i8;
        }
        return i9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        long j = this.f8811b;
        if (j != lVar.f8811b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        r rVar = this.f8810a;
        r rVar2 = lVar.f8810a;
        int i = rVar.f8822b;
        int i2 = rVar2.f8822b;
        while (j2 < this.f8811b) {
            long jMin = Math.min(rVar.f8823c - i, rVar2.f8823c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (rVar.f8821a[i] != rVar2.f8821a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == rVar.f8823c) {
                rVar = rVar.f;
                i = rVar.f8822b;
            }
            if (i2 == rVar2.f8823c) {
                rVar2 = rVar2.f;
                i2 = rVar2.f8822b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public long f() {
        long j = this.f8811b;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.f8811b);
        }
        r rVar = this.f8810a;
        int i = rVar.f8822b;
        int i2 = rVar.f8823c;
        if (i2 - i < 8) {
            return ((((long) e()) & KeyboardMap.kValueMask) << 32) | (KeyboardMap.kValueMask & ((long) e()));
        }
        byte[] bArr = rVar.f8821a;
        int i3 = i + 1;
        long j2 = (((long) bArr[i]) & 255) << 56;
        int i4 = i3 + 1;
        long j3 = ((((long) bArr[i3]) & 255) << 48) | j2;
        int i5 = i4 + 1;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i5 + 1;
        int i7 = i6 + 1;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 32) | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i7 + 1;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i8 + 1;
        long j7 = j6 | ((((long) bArr[i8]) & 255) << 8);
        int i10 = i9 + 1;
        long j8 = j7 | (((long) bArr[i9]) & 255);
        this.f8811b = j - 8;
        if (i10 == i2) {
            this.f8810a = rVar.b();
            s.a(rVar);
        } else {
            rVar.f8822b = i10;
        }
        return j8;
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public void g() {
        try {
            c(this.f8811b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public l clone() {
        l lVar = new l();
        if (this.f8811b == 0) {
            return lVar;
        }
        r rVarA = this.f8810a.a();
        lVar.f8810a = rVarA;
        rVarA.g = rVarA;
        rVarA.f = rVarA;
        r rVar = this.f8810a;
        while (true) {
            rVar = rVar.f;
            if (rVar == this.f8810a) {
                lVar.f8811b = this.f8811b;
                return lVar;
            }
            lVar.f8810a.g.a(rVar.a());
        }
    }

    public int hashCode() {
        r rVar = this.f8810a;
        if (rVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = rVar.f8823c;
            for (int i3 = rVar.f8822b; i3 < i2; i3++) {
                i = (i * 31) + rVar.f8821a[i3];
            }
            rVar = rVar.f;
        } while (rVar != this.f8810a);
        return i;
    }

    public o i() {
        long j = this.f8811b;
        if (j <= 2147483647L) {
            return b((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f8811b);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        r rVar = this.f8810a;
        if (rVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), rVar.f8823c - rVar.f8822b);
        byteBuffer.put(rVar.f8821a, rVar.f8822b, iMin);
        int i = rVar.f8822b + iMin;
        rVar.f8822b = i;
        this.f8811b -= (long) iMin;
        if (i == rVar.f8823c) {
            this.f8810a = rVar.b();
            s.a(rVar);
        }
        return iMin;
    }

    public String toString() {
        return i().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            r rVarA = a(1);
            int iMin = Math.min(i, 8192 - rVarA.f8823c);
            byteBuffer.get(rVarA.f8821a, rVarA.f8823c, iMin);
            i -= iMin;
            rVarA.f8823c += iMin;
        }
        this.f8811b += (long) iRemaining;
        return iRemaining;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public String a(long j) throws EOFException {
        return a(j, x.f8829a);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public byte[] b(long j) throws EOFException {
        x.a(this.f8811b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            a(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public String a(long j, Charset charset) throws EOFException {
        x.a(this.f8811b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        r rVar = this.f8810a;
        int i = rVar.f8822b;
        if (((long) i) + j > rVar.f8823c) {
            return new String(b(j), charset);
        }
        String str = new String(rVar.f8821a, i, (int) j, charset);
        int i2 = (int) (((long) rVar.f8822b) + j);
        rVar.f8822b = i2;
        this.f8811b -= j;
        if (i2 == rVar.f8823c) {
            this.f8810a = rVar.b();
            s.a(rVar);
        }
        return str;
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.v
    public long b(l lVar, long j) {
        if (lVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j >= 0) {
            long j2 = this.f8811b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            lVar.a(this, j);
            return j;
        }
        throw new IllegalArgumentException("byteCount < 0: " + j);
    }

    public o b(int i) {
        if (i == 0) {
            return o.f8813b;
        }
        return new t(this, i);
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public void c(long j) throws EOFException {
        while (j > 0) {
            if (this.f8810a != null) {
                int iMin = (int) Math.min(j, r0.f8823c - r0.f8822b);
                long j2 = iMin;
                this.f8811b -= j2;
                j -= j2;
                r rVar = this.f8810a;
                int i = rVar.f8822b + iMin;
                rVar.f8822b = i;
                if (i == rVar.f8823c) {
                    this.f8810a = rVar.b();
                    s.a(rVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public void a(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iA = a(bArr, i, bArr.length - i);
            if (iA == -1) {
                throw new EOFException();
            }
            i += iA;
        }
    }

    public int a(byte[] bArr, int i, int i2) {
        x.a(bArr.length, i, i2);
        r rVar = this.f8810a;
        if (rVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, rVar.f8823c - rVar.f8822b);
        System.arraycopy(rVar.f8821a, rVar.f8822b, bArr, i, iMin);
        int i3 = rVar.f8822b + iMin;
        rVar.f8822b = i3;
        this.f8811b -= (long) iMin;
        if (i3 == rVar.f8823c) {
            this.f8810a = rVar.b();
            s.a(rVar);
        }
        return iMin;
    }

    r a(int i) {
        if (i >= 1 && i <= 8192) {
            r rVar = this.f8810a;
            if (rVar == null) {
                r rVarA = s.a();
                this.f8810a = rVarA;
                rVarA.g = rVarA;
                rVarA.f = rVarA;
                return rVarA;
            }
            r rVar2 = rVar.g;
            return (rVar2.f8823c + i > 8192 || !rVar2.e) ? rVar2.a(s.a()) : rVar2;
        }
        throw new IllegalArgumentException();
    }

    public void a(l lVar, long j) {
        if (lVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (lVar != this) {
            x.a(lVar.f8811b, 0L, j);
            while (j > 0) {
                r rVar = lVar.f8810a;
                if (j < rVar.f8823c - rVar.f8822b) {
                    r rVar2 = this.f8810a;
                    r rVar3 = rVar2 != null ? rVar2.g : null;
                    if (rVar3 != null && rVar3.e) {
                        if ((((long) rVar3.f8823c) + j) - ((long) (rVar3.d ? 0 : rVar3.f8822b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            rVar.a(rVar3, (int) j);
                            lVar.f8811b -= j;
                            this.f8811b += j;
                            return;
                        }
                    }
                    lVar.f8810a = rVar.a((int) j);
                }
                r rVar4 = lVar.f8810a;
                long j2 = rVar4.f8823c - rVar4.f8822b;
                lVar.f8810a = rVar4.b();
                r rVar5 = this.f8810a;
                if (rVar5 == null) {
                    this.f8810a = rVar4;
                    rVar4.g = rVar4;
                    rVar4.f = rVar4;
                } else {
                    rVar5.g.a(rVar4).c();
                }
                lVar.f8811b -= j2;
                this.f8811b += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // com.efs.sdk.memleaksdk.monitor.internal.n
    public long a(byte b2) {
        return a(b2, 0L, LocationRequestCompat.PASSIVE_INTERVAL);
    }

    public long a(byte b2, long j, long j2) {
        r rVar;
        long j3 = 0;
        if (j >= 0 && j2 >= j) {
            long j4 = this.f8811b;
            long j5 = j2 > j4 ? j4 : j2;
            if (j == j5 || (rVar = this.f8810a) == null) {
                return -1L;
            }
            if (j4 - j < j) {
                while (j4 > j) {
                    rVar = rVar.g;
                    j4 -= (long) (rVar.f8823c - rVar.f8822b);
                }
            } else {
                while (true) {
                    long j6 = ((long) (rVar.f8823c - rVar.f8822b)) + j3;
                    if (j6 >= j) {
                        break;
                    }
                    rVar = rVar.f;
                    j3 = j6;
                }
                j4 = j3;
            }
            long j7 = j;
            while (j4 < j5) {
                byte[] bArr = rVar.f8821a;
                int iMin = (int) Math.min(rVar.f8823c, (((long) rVar.f8822b) + j5) - j4);
                for (int i = (int) ((((long) rVar.f8822b) + j7) - j4); i < iMin; i++) {
                    if (bArr[i] == b2) {
                        return ((long) (i - rVar.f8822b)) + j4;
                    }
                }
                j4 += (long) (rVar.f8823c - rVar.f8822b);
                rVar = rVar.f;
                j7 = j4;
            }
            return -1L;
        }
        throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f8811b), Long.valueOf(j), Long.valueOf(j2)));
    }
}
