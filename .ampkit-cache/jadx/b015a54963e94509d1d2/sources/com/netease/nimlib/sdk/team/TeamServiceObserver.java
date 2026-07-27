package com.netease.nimlib.sdk.team;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.team.model.TeamMember;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("群服务观察者")
@e
public interface TeamServiceObserver {
    void observeMemberRemove(Observer<List<TeamMember>> observer, boolean z);

    void observeMemberUpdate(Observer<List<TeamMember>> observer, boolean z);

    void observeTeamRemove(Observer<Team> observer, boolean z);

    void observeTeamUpdate(Observer<List<Team>> observer, boolean z);
}
