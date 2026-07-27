package defpackage;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class vp0 extends wl3 {
    @Override // defpackage.wl3
    protected Metadata b(fa2 fa2Var, ByteBuffer byteBuffer) {
        return new Metadata(c(new cq2(byteBuffer.array(), byteBuffer.limit())));
    }

    public EventMessage c(cq2 cq2Var) {
        return new EventMessage((String) mf.e(cq2Var.z()), (String) mf.e(cq2Var.z()), cq2Var.y(), cq2Var.y(), Arrays.copyOfRange(cq2Var.e(), cq2Var.f(), cq2Var.g()));
    }
}
