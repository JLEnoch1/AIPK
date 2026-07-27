package com.netease.nimlib.sdk.mixpush;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.mixpush.model.MixPushToken;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("第三方推送服务观察者")
@e
public interface MixPushServiceObserve {
    void observeMixPushToken(Observer<MixPushToken> observer, boolean z);
}
