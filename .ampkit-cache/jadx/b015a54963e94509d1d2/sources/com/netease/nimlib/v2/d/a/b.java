package com.netease.nimlib.v2.d.a;

import com.netease.nimlib.sdk.v2.friend.V2NIMFriendAddApplication;
import com.netease.nimlib.sdk.v2.friend.result.V2NIMFriendAddApplicationResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b implements V2NIMFriendAddApplicationResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<V2NIMFriendAddApplication> f17127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f17129c;

    public b(List<V2NIMFriendAddApplication> list, long j, boolean z) {
        this.f17127a = list;
        this.f17128b = j;
        this.f17129c = z;
    }

    @Override // com.netease.nimlib.sdk.v2.friend.result.V2NIMFriendAddApplicationResult
    public List<V2NIMFriendAddApplication> getInfos() {
        return this.f17127a;
    }

    @Override // com.netease.nimlib.sdk.v2.friend.result.V2NIMFriendAddApplicationResult
    public long getOffset() {
        return this.f17128b;
    }

    @Override // com.netease.nimlib.sdk.v2.friend.result.V2NIMFriendAddApplicationResult
    public boolean isFinished() {
        return this.f17129c;
    }

    public String toString() {
        return "V2NIMFriendAddApplicationResultImpl{infos=" + this.f17127a + ", offset=" + this.f17128b + ", isFinished=" + this.f17129c + '}';
    }
}
