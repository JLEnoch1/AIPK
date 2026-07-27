package com.ss.android.socialbase.downloader.impls;

/* JADX INFO: loaded from: classes5.dex */
public class xt implements com.ss.android.socialbase.downloader.downloader.g {
    @Override // com.ss.android.socialbase.downloader.downloader.g
    public int j(int i, com.ss.android.socialbase.downloader.g.jy jyVar) {
        if (jyVar.ordinal() <= com.ss.android.socialbase.downloader.g.jy.MODERATE.ordinal()) {
            return 1;
        }
        return jyVar == com.ss.android.socialbase.downloader.g.jy.GOOD ? i - 1 : i;
    }
}
