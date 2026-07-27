package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class wl3 implements da2 {
    @Override // defpackage.da2
    @Nullable
    public final Metadata a(fa2 fa2Var) {
        ByteBuffer byteBuffer = (ByteBuffer) mf.e(fa2Var.f9360c);
        mf.a(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (fa2Var.k()) {
            return null;
        }
        return b(fa2Var, byteBuffer);
    }

    @Nullable
    protected abstract Metadata b(fa2 fa2Var, ByteBuffer byteBuffer);
}
