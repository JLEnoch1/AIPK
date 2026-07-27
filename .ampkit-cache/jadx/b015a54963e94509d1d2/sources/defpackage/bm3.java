package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class bm3 extends sl3<yq3, zq3, SubtitleDecoderException> implements vq3 {
    private final String n;

    class a extends zq3 {
        a() {
        }

        @Override // defpackage.ba0
        public void p() {
            bm3.this.r(this);
        }
    }

    protected bm3(String str) {
        super(new yq3[2], new zq3[2]);
        this.n = str;
        u(1024);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.sl3
    @Nullable
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException j(yq3 yq3Var, zq3 zq3Var, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) mf.e(yq3Var.f9360c);
            zq3Var.q(yq3Var.e, z(byteBuffer.array(), byteBuffer.limit(), z), yq3Var.i);
            zq3Var.h(Integer.MIN_VALUE);
            return null;
        } catch (SubtitleDecoderException e) {
            return e;
        }
    }

    @Override // defpackage.vq3
    public void a(long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.sl3
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final yq3 g() {
        return new yq3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.sl3
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final zq3 h() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.sl3
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final SubtitleDecoderException i(Throwable th) {
        return new SubtitleDecoderException("Unexpected decode error", th);
    }

    protected abstract uq3 z(byte[] bArr, int i, boolean z) throws SubtitleDecoderException;
}
