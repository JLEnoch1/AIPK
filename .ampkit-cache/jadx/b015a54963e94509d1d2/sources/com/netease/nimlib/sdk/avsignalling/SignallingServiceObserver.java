package com.netease.nimlib.sdk.avsignalling;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import com.netease.nimlib.sdk.avsignalling.event.InviteAckEvent;
import com.netease.nimlib.sdk.avsignalling.event.MemberUpdateEvent;
import com.netease.nimlib.sdk.avsignalling.event.SyncChannelListEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("音视频信令服务观察者")
@e
public interface SignallingServiceObserver {
    void observeMemberUpdateNotification(Observer<MemberUpdateEvent> observer, boolean z);

    void observeOfflineNotification(Observer<ArrayList<ChannelCommonEvent>> observer, boolean z);

    void observeOnlineNotification(Observer<ChannelCommonEvent> observer, boolean z);

    void observeOtherClientInviteAckNotification(Observer<InviteAckEvent> observer, boolean z);

    void observeSyncChannelListNotification(Observer<ArrayList<SyncChannelListEvent>> observer, boolean z);
}
