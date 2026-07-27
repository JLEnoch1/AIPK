package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.f;
import com.google.android.exoplayer2.v0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class ft extends f {
    private final DecoderInputBuffer n;
    private final cq2 o;
    private long p;

    @Nullable
    private et q;
    private long r;

    public ft() {
        super(6);
        this.n = new DecoderInputBuffer(1);
        this.o = new cq2();
    }

    @Nullable
    private float[] P(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.o.Q(byteBuffer.array(), byteBuffer.limit());
        this.o.S(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.o.s());
        }
        return fArr;
    }

    private void Q() {
        et etVar = this.q;
        if (etVar != null) {
            etVar.d();
        }
    }

    @Override // com.google.android.exoplayer2.f
    protected void F() {
        Q();
    }

    @Override // com.google.android.exoplayer2.f
    protected void H(long j, boolean z) {
        this.r = Long.MIN_VALUE;
        Q();
    }

    @Override // com.google.android.exoplayer2.f
    protected void L(v0[] v0VarArr, long j, long j2) {
        this.p = j2;
    }

    @Override // defpackage.x53
    public int a(v0 v0Var) {
        return "application/x-camera-motion".equals(v0Var.l) ? w53.a(4) : w53.a(0);
    }

    @Override // com.google.android.exoplayer2.c2
    public boolean c() {
        return g();
    }

    @Override // com.google.android.exoplayer2.c2, defpackage.x53
    public String getName() {
        return "CameraMotionRenderer";
    }

    @Override // com.google.android.exoplayer2.c2
    public boolean isReady() {
        return true;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.z1.b
    public void j(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 8) {
            this.q = (et) obj;
        } else {
            super.j(i, obj);
        }
    }

    @Override // com.google.android.exoplayer2.c2
    public void s(long j, long j2) {
        while (!g() && this.r < 100000 + j) {
            this.n.g();
            if (M(A(), this.n, 0) != -4 || this.n.l()) {
                return;
            }
            DecoderInputBuffer decoderInputBuffer = this.n;
            this.r = decoderInputBuffer.e;
            if (this.q != null && !decoderInputBuffer.k()) {
                this.n.r();
                float[] fArrP = P((ByteBuffer) p54.j(this.n.f9360c));
                if (fArrP != null) {
                    ((et) p54.j(this.q)).b(this.r - this.p, fArrP);
                }
            }
        }
    }
}
