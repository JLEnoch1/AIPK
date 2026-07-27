package com.netease.nimlib.v2.p.a;

import com.netease.nimlib.sdk.v2.team.model.V2NIMTeam;
import com.netease.nimlib.sdk.v2.team.result.V2NIMCreateTeamResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMCreateTeamResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private V2NIMTeam f17500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f17501b;

    public a() {
    }

    @Override // com.netease.nimlib.sdk.v2.team.result.V2NIMCreateTeamResult
    public List<String> getFailedList() {
        return this.f17501b;
    }

    @Override // com.netease.nimlib.sdk.v2.team.result.V2NIMCreateTeamResult
    public V2NIMTeam getTeam() {
        return this.f17500a;
    }

    public a(V2NIMTeam v2NIMTeam, List<String> list) {
        this.f17500a = v2NIMTeam;
        this.f17501b = list;
    }
}
