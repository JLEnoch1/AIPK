package com.netease.nimlib.sdk;

import android.util.Pair;
import com.netease.nim.highavailable.enums.HAvailableDownloadAuthType;

/* JADX INFO: loaded from: classes4.dex */
public interface FcsDownloadAuthStrategy {
    Pair<String, String> getAuthRefer();

    String getCustomAuthToken(String str);

    HAvailableDownloadAuthType getDownloadAuthType();
}
