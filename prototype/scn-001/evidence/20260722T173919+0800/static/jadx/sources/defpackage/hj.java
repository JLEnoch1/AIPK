package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import defpackage.jd2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<byte[]> f21907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21909c;
    public final int d;
    public final float e;

    @Nullable
    public final String f;

    private hj(List<byte[]> list, int i, int i2, int i3, float f, @Nullable String str) {
        this.f21907a = list;
        this.f21908b = i;
        this.f21909c = i2;
        this.d = i3;
        this.e = f;
        this.f = str;
    }

    private static byte[] a(cq2 cq2Var) {
        int iL = cq2Var.L();
        int iF = cq2Var.f();
        cq2Var.T(iL);
        return ky.d(cq2Var.e(), iF, iL);
    }

    public static hj b(cq2 cq2Var) throws ParserException {
        String strA;
        int i;
        int i2;
        float f;
        try {
            cq2Var.T(4);
            int iF = (cq2Var.F() & 3) + 1;
            if (iF == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iF2 = cq2Var.F() & 31;
            for (int i3 = 0; i3 < iF2; i3++) {
                arrayList.add(a(cq2Var));
            }
            int iF3 = cq2Var.F();
            for (int i4 = 0; i4 < iF3; i4++) {
                arrayList.add(a(cq2Var));
            }
            if (iF2 > 0) {
                jd2.c cVarL = jd2.l((byte[]) arrayList.get(0), iF, ((byte[]) arrayList.get(0)).length);
                int i5 = cVarL.f;
                int i6 = cVarL.g;
                float f2 = cVarL.h;
                strA = ky.a(cVarL.f23030a, cVarL.f23031b, cVarL.f23032c);
                i = i5;
                i2 = i6;
                f = f2;
            } else {
                strA = null;
                i = -1;
                i2 = -1;
                f = 1.0f;
            }
            return new hj(arrayList, iF, i, i2, f, strA);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e);
        }
    }
}
