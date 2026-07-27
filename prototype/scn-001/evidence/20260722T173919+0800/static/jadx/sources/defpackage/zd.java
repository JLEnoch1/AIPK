package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zd extends wl3 {
    @Nullable
    private static Metadata c(bq2 bq2Var) {
        bq2Var.r(12);
        int iD = (bq2Var.d() + bq2Var.h(12)) - 4;
        bq2Var.r(44);
        bq2Var.s(bq2Var.h(12));
        bq2Var.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strL = null;
            if (bq2Var.d() >= iD) {
                break;
            }
            bq2Var.r(48);
            int iH = bq2Var.h(8);
            bq2Var.r(4);
            int iD2 = bq2Var.d() + bq2Var.h(12);
            String strL2 = null;
            while (bq2Var.d() < iD2) {
                int iH2 = bq2Var.h(8);
                int iH3 = bq2Var.h(8);
                int iD3 = bq2Var.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = bq2Var.h(16);
                    bq2Var.r(8);
                    if (iH4 == 3) {
                        while (bq2Var.d() < iD3) {
                            strL = bq2Var.l(bq2Var.h(8), iw.f22874a);
                            int iH5 = bq2Var.h(8);
                            for (int i = 0; i < iH5; i++) {
                                bq2Var.s(bq2Var.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strL2 = bq2Var.l(iH3, iw.f22874a);
                }
                bq2Var.p(iD3 * 8);
            }
            bq2Var.p(iD2 * 8);
            if (strL != null && strL2 != null) {
                arrayList.add(new AppInfoTable(iH, strL + strL2));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // defpackage.wl3
    @Nullable
    protected Metadata b(fa2 fa2Var, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new bq2(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
