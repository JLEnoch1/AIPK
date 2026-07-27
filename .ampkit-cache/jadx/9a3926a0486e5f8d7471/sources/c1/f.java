package c1;

import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import okhttp3.dnsoverhttps.DnsOverHttps;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public final class f implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q2.h f3327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3329d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3332g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f3330e = new byte[DnsOverHttps.MAX_RESPONSE_SIZE];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f3326a = new byte[_BufferKt.SEGMENTING_THRESHOLD];

    public f(q2.h hVar, long j6, long j7) {
        this.f3327b = hVar;
        this.f3329d = j6;
        this.f3328c = j7;
    }

    private void q(int i6) {
        if (i6 != -1) {
            this.f3329d += (long) i6;
        }
    }

    private void r(int i6) {
        int i7 = this.f3331f + i6;
        byte[] bArr = this.f3330e;
        if (i7 > bArr.length) {
            this.f3330e = Arrays.copyOf(this.f3330e, s0.r(bArr.length * 2, DnsOverHttps.MAX_RESPONSE_SIZE + i7, i7 + 524288));
        }
    }

    private int s(byte[] bArr, int i6, int i7) {
        int i8 = this.f3332g;
        if (i8 == 0) {
            return 0;
        }
        int iMin = Math.min(i8, i7);
        System.arraycopy(this.f3330e, 0, bArr, i6, iMin);
        w(iMin);
        return iMin;
    }

    private int t(byte[] bArr, int i6, int i7, int i8, boolean z5) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i9 = this.f3327b.read(bArr, i6 + i8, i7 - i8);
        if (i9 != -1) {
            return i8 + i9;
        }
        if (i8 == 0 && z5) {
            return -1;
        }
        throw new EOFException();
    }

    private int u(int i6) {
        int iMin = Math.min(this.f3332g, i6);
        w(iMin);
        return iMin;
    }

    private void w(int i6) {
        int i7 = this.f3332g - i6;
        this.f3332g = i7;
        this.f3331f = 0;
        byte[] bArr = this.f3330e;
        byte[] bArr2 = i7 < bArr.length - 524288 ? new byte[DnsOverHttps.MAX_RESPONSE_SIZE + i7] : bArr;
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        this.f3330e = bArr2;
    }

    @Override // c1.j
    public long a() {
        return this.f3328c;
    }

    @Override // c1.j
    public int c(int i6) throws EOFException, InterruptedIOException {
        int iU = u(i6);
        if (iU == 0) {
            byte[] bArr = this.f3326a;
            iU = t(bArr, 0, Math.min(i6, bArr.length), 0, true);
        }
        q(iU);
        return iU;
    }

    @Override // c1.j
    public boolean d(byte[] bArr, int i6, int i7, boolean z5) throws EOFException, InterruptedIOException {
        int iS = s(bArr, i6, i7);
        while (iS < i7 && iS != -1) {
            iS = t(bArr, i6, i7, iS, z5);
        }
        q(iS);
        return iS != -1;
    }

    @Override // c1.j
    public int e(byte[] bArr, int i6, int i7) throws EOFException, InterruptedIOException {
        int iMin;
        r(i7);
        int i8 = this.f3332g;
        int i9 = this.f3331f;
        int i10 = i8 - i9;
        if (i10 == 0) {
            iMin = t(this.f3330e, i9, i7, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f3332g += iMin;
        } else {
            iMin = Math.min(i7, i10);
        }
        System.arraycopy(this.f3330e, this.f3331f, bArr, i6, iMin);
        this.f3331f += iMin;
        return iMin;
    }

    @Override // c1.j
    public void g() {
        this.f3331f = 0;
    }

    @Override // c1.j
    public void h(int i6) throws EOFException, InterruptedIOException {
        v(i6, false);
    }

    @Override // c1.j
    public boolean j(int i6, boolean z5) throws EOFException, InterruptedIOException {
        r(i6);
        int iT = this.f3332g - this.f3331f;
        while (iT < i6) {
            iT = t(this.f3330e, this.f3331f, i6, iT, z5);
            if (iT == -1) {
                return false;
            }
            this.f3332g = this.f3331f + iT;
        }
        this.f3331f += i6;
        return true;
    }

    @Override // c1.j
    public boolean l(byte[] bArr, int i6, int i7, boolean z5) {
        if (!j(i7, z5)) {
            return false;
        }
        System.arraycopy(this.f3330e, this.f3331f - i7, bArr, i6, i7);
        return true;
    }

    @Override // c1.j
    public long m() {
        return this.f3329d + ((long) this.f3331f);
    }

    @Override // c1.j
    public void n(byte[] bArr, int i6, int i7) {
        l(bArr, i6, i7, false);
    }

    @Override // c1.j
    public void o(int i6) throws EOFException, InterruptedIOException {
        j(i6, false);
    }

    @Override // c1.j
    public long p() {
        return this.f3329d;
    }

    @Override // c1.j, q2.h
    public int read(byte[] bArr, int i6, int i7) throws EOFException, InterruptedIOException {
        int iS = s(bArr, i6, i7);
        if (iS == 0) {
            iS = t(bArr, i6, i7, 0, true);
        }
        q(iS);
        return iS;
    }

    @Override // c1.j
    public void readFully(byte[] bArr, int i6, int i7) throws EOFException, InterruptedIOException {
        d(bArr, i6, i7, false);
    }

    public boolean v(int i6, boolean z5) throws EOFException, InterruptedIOException {
        int iU = u(i6);
        while (iU < i6 && iU != -1) {
            iU = t(this.f3326a, -iU, Math.min(i6, this.f3326a.length + iU), iU, z5);
        }
        q(iU);
        return iU != -1;
    }
}
