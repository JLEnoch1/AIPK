package com.netease.nimlib.v2.p.a;

import com.netease.nimlib.sdk.v2.team.model.V2NIMTeamMember;
import com.netease.nimlib.sdk.v2.team.result.V2NIMTeamMemberListResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class f implements V2NIMTeamMemberListResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<V2NIMTeamMember> f17516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17517c;

    public void a(String str) {
        this.f17515a = str;
    }

    @Override // com.netease.nimlib.sdk.v2.team.result.V2NIMTeamMemberListResult
    public List<V2NIMTeamMember> getMemberList() {
        return this.f17516b;
    }

    @Override // com.netease.nimlib.sdk.v2.team.result.V2NIMTeamMemberListResult
    public String getNextToken() {
        return this.f17515a;
    }

    @Override // com.netease.nimlib.sdk.v2.team.result.V2NIMTeamMemberListResult
    public boolean isFinished() {
        return this.f17517c;
    }

    public void a(List<V2NIMTeamMember> list) {
        this.f17516b = list;
    }

    public void a(boolean z) {
        this.f17517c = z;
    }
}
