package u3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f14036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f14037b;

    public d(a aVar) {
        this.f14036a = aVar;
        ArrayList arrayList = new ArrayList();
        this.f14037b = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }

    private b a(int i6) {
        if (i6 >= this.f14037b.size()) {
            List list = this.f14037b;
            b bVarI = (b) list.get(list.size() - 1);
            for (int size = this.f14037b.size(); size <= i6; size++) {
                a aVar = this.f14036a;
                bVarI = bVarI.i(new b(aVar, new int[]{1, aVar.c((size - 1) + aVar.d())}));
                this.f14037b.add(bVarI);
            }
        }
        return (b) this.f14037b.get(i6);
    }

    public void b(int[] iArr, int i6) {
        if (i6 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i6;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        b bVarA = a(i6);
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        int[] iArrE = new b(this.f14036a, iArr2).j(i6, 1).b(bVarA)[1].e();
        int length2 = i6 - iArrE.length;
        for (int i7 = 0; i7 < length2; i7++) {
            iArr[length + i7] = 0;
        }
        System.arraycopy(iArrE, 0, iArr, length + length2, iArrE.length);
    }
}
