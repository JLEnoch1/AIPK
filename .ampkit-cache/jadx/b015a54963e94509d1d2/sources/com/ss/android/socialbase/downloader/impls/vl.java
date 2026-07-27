package com.ss.android.socialbase.downloader.impls;

/* JADX INFO: loaded from: classes5.dex */
public class vl {
    private static volatile com.ss.android.socialbase.downloader.downloader.az j;
    private static volatile com.ss.android.socialbase.downloader.downloader.az xt;

    public static com.ss.android.socialbase.downloader.downloader.az j(boolean z) {
        if (z && com.ss.android.socialbase.downloader.downloader.cw.hl()) {
            if (xt == null) {
                synchronized (vl.class) {
                    if (xt == null) {
                        xt = com.ss.android.socialbase.downloader.downloader.cw.b().xt();
                    }
                }
            }
            return xt;
        }
        if (j == null) {
            synchronized (vl.class) {
                if (j == null) {
                    j = new av();
                }
            }
        }
        return j;
    }
}
