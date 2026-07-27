package o1;

import com.google.android.exoplayer2.util.x;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import n1.e;
import n1.h;

/* JADX INFO: loaded from: classes.dex */
public final class b extends h {
    private static n1.a c(x xVar) {
        xVar.r(12);
        int iD = (xVar.d() + xVar.h(12)) - 4;
        xVar.r(44);
        xVar.s(xVar.h(12));
        xVar.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strL = null;
            if (xVar.d() >= iD) {
                break;
            }
            xVar.r(48);
            int iH = xVar.h(8);
            xVar.r(4);
            int iD2 = xVar.d() + xVar.h(12);
            String strL2 = null;
            while (xVar.d() < iD2) {
                int iH2 = xVar.h(8);
                int iH3 = xVar.h(8);
                int iD3 = xVar.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = xVar.h(16);
                    xVar.r(8);
                    if (iH4 == 3) {
                        while (xVar.d() < iD3) {
                            strL = xVar.l(xVar.h(8), com.google.common.base.b.f5711a);
                            int iH5 = xVar.h(8);
                            for (int i6 = 0; i6 < iH5; i6++) {
                                xVar.s(xVar.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strL2 = xVar.l(iH3, com.google.common.base.b.f5711a);
                }
                xVar.p(iD3 * 8);
            }
            xVar.p(iD2 * 8);
            if (strL != null && strL2 != null) {
                arrayList.add(new a(iH, strL2.length() != 0 ? strL.concat(strL2) : new String(strL)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new n1.a(arrayList);
    }

    @Override // n1.h
    protected n1.a b(e eVar, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new x(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
