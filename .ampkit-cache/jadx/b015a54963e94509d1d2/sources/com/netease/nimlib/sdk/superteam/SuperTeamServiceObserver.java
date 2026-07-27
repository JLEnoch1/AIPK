package com.netease.nimlib.sdk.superteam;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("超大群服务观察者")
@e
public interface SuperTeamServiceObserver {
    void observeMemberRemove(Observer<List<SuperTeamMember>> observer, boolean z);

    void observeMemberUpdate(Observer<List<SuperTeamMember>> observer, boolean z);

    void observeReceiveMessage(Observer<List<IMMessage>> observer, boolean z);

    void observeTeamRemove(Observer<SuperTeam> observer, boolean z);

    void observeTeamUpdate(Observer<List<SuperTeam>> observer, boolean z);
}
