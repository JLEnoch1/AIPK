package com.netease.nimlib.session;

import com.netease.nimlib.sdk.msg.model.RecentSession;
import com.netease.nimlib.sdk.msg.model.RecentSessionList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class s implements RecentSessionList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f16731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<RecentSession> f16732b;

    public s(boolean z, List<RecentSession> list) {
        this.f16731a = z;
        this.f16732b = list;
    }

    @Override // com.netease.nimlib.sdk.msg.model.RecentSessionList
    public List<RecentSession> getSessionList() {
        return this.f16732b;
    }

    @Override // com.netease.nimlib.sdk.msg.model.RecentSessionList
    public boolean hasMore() {
        return this.f16731a;
    }
}
