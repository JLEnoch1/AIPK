package com.netease.nimlib.v2.chatroom.g;

import com.netease.nimlib.sdk.v2.chatroom.model.V2NIMChatroomMember;
import com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomMemberListResult;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class f implements V2NIMChatroomMemberListResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<V2NIMChatroomMember> f17015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17017c;

    public void a(List<V2NIMChatroomMember> list) {
        this.f17015a = list;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomMemberListResult
    public List<V2NIMChatroomMember> getMemberList() {
        return this.f17015a;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomMemberListResult
    public String getPageToken() {
        return this.f17016b;
    }

    @Override // com.netease.nimlib.sdk.v2.chatroom.result.V2NIMChatroomMemberListResult
    public boolean isFinished() {
        return this.f17017c;
    }

    public void a(String str) {
        this.f17016b = str;
    }

    public void a(boolean z) {
        this.f17017c = z;
    }
}
