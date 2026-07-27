package com.netease.nimlib.sdk.passthrough;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.passthrough.model.PassthroughNotifyData;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("透传服务观察者")
@e
public interface PassthroughServiceObserve {
    void observePassthroughNotify(Observer<PassthroughNotifyData> observer, boolean z);
}
