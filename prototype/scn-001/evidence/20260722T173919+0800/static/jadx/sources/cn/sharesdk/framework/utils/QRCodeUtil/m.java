package cn.sharesdk.framework.utils.QRCodeUtil;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f2859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<h> f2860b;

    public m(g gVar) {
        this.f2859a = gVar;
        ArrayList arrayList = new ArrayList();
        this.f2860b = arrayList;
        arrayList.add(new h(gVar, new int[]{1}));
    }

    private h a(int i) {
        if (i >= this.f2860b.size()) {
            List<h> list = this.f2860b;
            h hVarB = list.get(list.size() - 1);
            for (int size = this.f2860b.size(); size <= i; size++) {
                g gVar = this.f2859a;
                hVarB = hVarB.b(new h(gVar, new int[]{1, gVar.a((size - 1) + gVar.b())}));
                this.f2860b.add(hVarB);
            }
        }
        return this.f2860b.get(i);
    }

    public void a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                h hVarA = a(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] iArrA = new h(this.f2859a, iArr2).a(i, 1).c(hVarA)[1].a();
                int length2 = i - iArrA.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    iArr[length + i2] = 0;
                }
                System.arraycopy(iArrA, 0, iArr, length + length2, iArrA.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }
}
