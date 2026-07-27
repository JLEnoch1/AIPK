package com.netease.nimlib.sdk.settings;

import com.netease.nimlib.sdk.InvocationFuture;

/* JADX INFO: loaded from: classes4.dex */
public interface SettingsService {
    boolean isMultiportPushOpen();

    InvocationFuture<Void> updateMultiportPushConfig(boolean z);
}
