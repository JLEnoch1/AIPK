package com.netease.nimlib.sdk.friend;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.friend.model.BlackListChangedNotify;
import com.netease.nimlib.sdk.friend.model.FriendChangedNotify;
import com.netease.nimlib.sdk.friend.model.MuteListChangedNotify;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("好友关系服务观察者")
@e
public interface FriendServiceObserve {
    void observeBlackListChangedNotify(Observer<BlackListChangedNotify> observer, boolean z);

    void observeFriendChangedNotify(Observer<FriendChangedNotify> observer, boolean z);

    void observeMuteListChangedNotify(Observer<MuteListChangedNotify> observer, boolean z);
}
