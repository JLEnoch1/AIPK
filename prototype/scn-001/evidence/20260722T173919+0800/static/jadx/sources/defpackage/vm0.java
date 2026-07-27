package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class vm0 extends bm3 {
    private final wm0 o;

    public vm0(List<byte[]> list) {
        super("DvbDecoder");
        cq2 cq2Var = new cq2(list.get(0));
        this.o = new wm0(cq2Var.L(), cq2Var.L());
    }

    @Override // defpackage.bm3
    protected uq3 z(byte[] bArr, int i, boolean z) {
        if (z) {
            this.o.r();
        }
        return new xm0(this.o.b(bArr, i));
    }
}
