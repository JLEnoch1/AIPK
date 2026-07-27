package com.netease.nimlib.sdk.auth;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.auth.constant.LoginSyncStatus;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("用户认证服务观察者")
@e
public interface AuthServiceObserver {
    void observeDataReady(Observer<Void> observer, boolean z);

    void observeLoginSyncDataStatus(Observer<LoginSyncStatus> observer, boolean z);

    void observeLoginSyncSuperTeamMembersCompleteResult(Observer<Boolean> observer, boolean z);

    void observeLoginSyncTeamMembersCompleteResult(Observer<Boolean> observer, boolean z);

    void observeOnlineStatus(Observer<StatusCode> observer, boolean z);

    void observeOtherClients(Observer<List<OnlineClient>> observer, boolean z);
}
