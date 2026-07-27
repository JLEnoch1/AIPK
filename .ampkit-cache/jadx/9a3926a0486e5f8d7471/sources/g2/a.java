package g2;

import com.google.android.exoplayer2.util.y;
import e2.d;
import e2.f;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final b f10618o;

    public a(List list) {
        super("DvbDecoder");
        y yVar = new y((byte[]) list.get(0));
        this.f10618o = new b(yVar.G(), yVar.G());
    }

    @Override // e2.d
    protected f A(byte[] bArr, int i6, boolean z5) {
        if (z5) {
            this.f10618o.r();
        }
        return new c(this.f10618o.b(bArr, i6));
    }
}
