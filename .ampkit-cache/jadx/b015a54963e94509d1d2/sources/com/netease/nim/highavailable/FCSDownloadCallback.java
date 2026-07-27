package com.netease.nim.highavailable;

import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public interface FCSDownloadCallback {
    void onDownloadProgress(long j, long j2);

    void onDownloadResult(HAvailableFCSErrorCode hAvailableFCSErrorCode, int i, String str);

    void onDownloadSpeed(long j);
}
