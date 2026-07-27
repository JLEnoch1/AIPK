package y1;

import com.google.android.exoplayer2.s0;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f14738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f14739k;

    public k(q2.l lVar, q2.o oVar, int i6, s0 s0Var, int i7, Object obj, byte[] bArr) {
        k kVar;
        byte[] bArr2;
        super(lVar, oVar, i6, s0Var, i7, obj, -9223372036854775807L, -9223372036854775807L);
        if (bArr == null) {
            bArr2 = com.google.android.exoplayer2.util.s0.f4806f;
            kVar = this;
        } else {
            kVar = this;
            bArr2 = bArr;
        }
        kVar.f14738j = bArr2;
    }

    private void i(int i6) {
        byte[] bArr = this.f14738j;
        if (bArr.length < i6 + Http2.INITIAL_MAX_FRAME_SIZE) {
            this.f14738j = Arrays.copyOf(bArr, bArr.length + Http2.INITIAL_MAX_FRAME_SIZE);
        }
    }

    @Override // q2.d0.e
    public final void a() {
        try {
            this.f14701i.b(this.f14694b);
            int i6 = 0;
            int i7 = 0;
            while (i6 != -1 && !this.f14739k) {
                i(i7);
                i6 = this.f14701i.read(this.f14738j, i7, Http2.INITIAL_MAX_FRAME_SIZE);
                if (i6 != -1) {
                    i7 += i6;
                }
            }
            if (!this.f14739k) {
                g(this.f14738j, i7);
            }
        } finally {
            com.google.android.exoplayer2.util.s0.o(this.f14701i);
        }
    }

    @Override // q2.d0.e
    public final void c() {
        this.f14739k = true;
    }

    protected abstract void g(byte[] bArr, int i6);

    public byte[] h() {
        return this.f14738j;
    }
}
