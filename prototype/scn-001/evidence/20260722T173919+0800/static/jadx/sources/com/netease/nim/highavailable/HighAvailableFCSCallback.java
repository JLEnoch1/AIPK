package com.netease.nim.highavailable;

import com.netease.nim.highavailable.enums.HAvailableFCSChannelFunID;

/* JADX INFO: loaded from: classes4.dex */
public interface HighAvailableFCSCallback {
    void fcsChannelRequest(HAvailableFCSChannelFunID hAvailableFCSChannelFunID, int i, long j, byte[] bArr, FCSChannelResponseCallback fCSChannelResponseCallback);

    void getCustomAuthToken(String str, FCSCustomAuthTokenCallback fCSCustomAuthTokenCallback);

    void onInitCallback(boolean z);
}
