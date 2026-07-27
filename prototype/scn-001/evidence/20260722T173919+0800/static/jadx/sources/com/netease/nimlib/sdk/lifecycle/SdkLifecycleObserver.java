package com.netease.nimlib.sdk.lifecycle;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("SDK生命周期观察者")
@e
public interface SdkLifecycleObserver {
    void observeMainProcessInitCompleteResult(Observer<Boolean> observer, boolean z);
}
