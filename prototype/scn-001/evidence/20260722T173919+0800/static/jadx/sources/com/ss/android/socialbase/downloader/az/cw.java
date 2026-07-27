package com.ss.android.socialbase.downloader.az;

import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.r.a;
import com.ss.android.socialbase.downloader.r.kt;

/* JADX INFO: loaded from: classes5.dex */
public class cw {
    public static void j(int i, SparseArray<a> sparseArray, boolean z, com.ss.android.socialbase.downloader.ae.cw cwVar, com.ss.android.socialbase.downloader.up.j jVar) {
        SparseArray<a> sparseArrayClone;
        if (!z || sparseArray == null) {
            return;
        }
        try {
            if (sparseArray.size() <= 0) {
                return;
            }
            synchronized (sparseArray) {
                sparseArrayClone = sparseArray.clone();
            }
            for (int i2 = 0; i2 < sparseArrayClone.size(); i2++) {
                a aVar = sparseArrayClone.get(sparseArrayClone.keyAt(i2));
                if (aVar != null) {
                    if (i == 1) {
                        aVar.j(cwVar);
                    } else if (i == 2) {
                        aVar.xt(cwVar);
                    } else if (i == 4) {
                        aVar.cw(cwVar);
                    } else if (i == 5) {
                        aVar.xt(cwVar, jVar);
                    } else if (i == 6) {
                        aVar.tl(cwVar);
                    } else if (i == 7) {
                        aVar.cw(cwVar, jVar);
                    } else if (i != 11) {
                        switch (i) {
                            case -7:
                                if (aVar instanceof com.ss.android.socialbase.downloader.r.cw) {
                                    ((com.ss.android.socialbase.downloader.r.cw) aVar).oq(cwVar);
                                }
                                break;
                            case -6:
                                aVar.g(cwVar);
                                break;
                            case -5:
                            case -2:
                                aVar.r(cwVar);
                                break;
                            case -4:
                                aVar.m(cwVar);
                                break;
                            case -3:
                                aVar.up(cwVar);
                                break;
                            case -1:
                                aVar.j(cwVar, jVar);
                                break;
                        }
                    } else if (aVar instanceof kt) {
                        ((kt) aVar).ae(cwVar);
                    }
                }
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }
}
