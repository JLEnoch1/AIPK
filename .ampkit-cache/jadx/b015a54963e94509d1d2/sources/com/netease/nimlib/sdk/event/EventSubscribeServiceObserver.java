package com.netease.nimlib.sdk.event;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.event.model.Event;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("事件订阅服务观察者")
@e
public interface EventSubscribeServiceObserver {
    void observeEventChanged(Observer<List<Event>> observer, boolean z);
}
