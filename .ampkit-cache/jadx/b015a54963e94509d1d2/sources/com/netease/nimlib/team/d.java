package com.netease.nimlib.team;

import com.netease.nimlib.sdk.team.model.Team;
import com.netease.nimlib.sdk.team.model.TeamInfoResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d implements TeamInfoResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f16801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Team> f16802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Long> f16803c;

    public d(int i, List<Team> list, List<Long> list2) {
        this.f16801a = i;
        this.f16802b = list;
        this.f16803c = list2;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamInfoResult
    public int getCode() {
        return this.f16801a;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamInfoResult
    public List<Long> getFailedTeamIdList() {
        return this.f16803c;
    }

    @Override // com.netease.nimlib.sdk.team.model.TeamInfoResult
    public List<Team> getTeamInfoList() {
        return this.f16802b;
    }
}
