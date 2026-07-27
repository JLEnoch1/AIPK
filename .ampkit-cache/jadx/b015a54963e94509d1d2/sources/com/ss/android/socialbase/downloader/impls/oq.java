package com.ss.android.socialbase.downloader.impls;

import com.netease.nimlib.sdk.SDKOptions;
import com.ss.android.socialbase.downloader.downloader.kt;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes5.dex */
public class oq implements kt {
    @Override // com.ss.android.socialbase.downloader.downloader.kt
    public long j(int i, int i2) {
        if (i == 1) {
            return SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL;
        }
        if (i == 2) {
            return 15000L;
        }
        if (i == 3) {
            return 30000L;
        }
        if (i > 3) {
            return Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        }
        return 0L;
    }
}
