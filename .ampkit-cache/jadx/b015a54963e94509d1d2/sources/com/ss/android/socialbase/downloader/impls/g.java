package com.ss.android.socialbase.downloader.impls;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class g implements com.ss.android.socialbase.downloader.downloader.jy {
    @Override // com.ss.android.socialbase.downloader.downloader.jy
    public int j(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        String strUp = com.ss.android.socialbase.downloader.az.m.up(String.format("%s_%s", str, str2));
        if (TextUtils.isEmpty(strUp)) {
            return 0;
        }
        return strUp.hashCode();
    }
}
