package com.netease.nimlib.v2.p.a;

import com.netease.nimlib.sdk.v2.team.model.V2NIMTeamJoinActionInfo;
import com.netease.nimlib.sdk.v2.team.result.V2NIMTeamJoinActionInfoResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d implements V2NIMTeamJoinActionInfoResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<V2NIMTeamJoinActionInfo> f17509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f17510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17511c;

    public void a(List<V2NIMTeamJoinActionInfo> list) {
        this.f17509a = list;
    }

    @Override // com.netease.nimlib.sdk.v2.team.result.V2NIMTeamJoinActionInfoResult
    public List<V2NIMTeamJoinActionInfo> getInfos() {
        return this.f17509a;
    }

    @Override // com.netease.nimlib.sdk.v2.team.result.V2NIMTeamJoinActionInfoResult
    public long getOffset() {
        return this.f17510b;
    }

    @Override // com.netease.nimlib.sdk.v2.team.result.V2NIMTeamJoinActionInfoResult
    public boolean isFinished() {
        return this.f17511c;
    }

    public void a(long j) {
        this.f17510b = j;
    }

    public void a(boolean z) {
        this.f17511c = z;
    }
}
