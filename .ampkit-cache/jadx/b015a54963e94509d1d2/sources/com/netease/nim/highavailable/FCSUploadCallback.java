package com.netease.nim.highavailable;

import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nim.highavailable.enums.HAvailableFCSUploadPluginTag;

/* JADX INFO: loaded from: classes4.dex */
public interface FCSUploadCallback {
    void onUploadProgress(long j, long j2);

    void onUploadResult(HAvailableFCSErrorCode hAvailableFCSErrorCode, int i, String str);

    void onUploadResume(long j, long j2, HAvailableFCSUploadPluginTag hAvailableFCSUploadPluginTag);

    void onUploadSpeed(long j);
}
