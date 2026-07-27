package s2;

import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.r;
import com.google.android.exoplayer2.util.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f13434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f13438e;

    private a(List list, int i6, int i7, int i8, float f6) {
        this.f13434a = list;
        this.f13435b = i6;
        this.f13436c = i7;
        this.f13437d = i8;
        this.f13438e = f6;
    }

    private static byte[] a(y yVar) {
        int iG = yVar.G();
        int iD = yVar.d();
        yVar.N(iG);
        return com.google.android.exoplayer2.util.d.c(yVar.c(), iD, iG);
    }

    public static a b(y yVar) throws f1 {
        int i6;
        int i7;
        float f6;
        try {
            yVar.N(4);
            int iA = (yVar.A() & 3) + 1;
            if (iA == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iA2 = yVar.A() & 31;
            for (int i8 = 0; i8 < iA2; i8++) {
                arrayList.add(a(yVar));
            }
            int iA3 = yVar.A();
            for (int i9 = 0; i9 < iA3; i9++) {
                arrayList.add(a(yVar));
            }
            if (iA2 > 0) {
                r.b bVarI = com.google.android.exoplayer2.util.r.i((byte[]) arrayList.get(0), iA, ((byte[]) arrayList.get(0)).length);
                int i10 = bVarI.f4791e;
                int i11 = bVarI.f4792f;
                f6 = bVarI.f4793g;
                i6 = i10;
                i7 = i11;
            } else {
                i6 = -1;
                i7 = -1;
                f6 = 1.0f;
            }
            return new a(arrayList, iA, i6, i7, f6);
        } catch (ArrayIndexOutOfBoundsException e6) {
            throw new f1("Error parsing AVC config", e6);
        }
    }
}
