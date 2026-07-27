package com.netease.nimlib.v2.i.b;

import com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickComment;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickCommentNotification;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageQuickCommentType;

/* JADX INFO: loaded from: classes4.dex */
public class h implements V2NIMMessageQuickCommentNotification {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final V2NIMMessageQuickCommentType f17327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V2NIMMessageQuickComment f17328b;

    public h(V2NIMMessageQuickCommentType v2NIMMessageQuickCommentType, V2NIMMessageQuickComment v2NIMMessageQuickComment) {
        this.f17327a = v2NIMMessageQuickCommentType;
        this.f17328b = v2NIMMessageQuickComment;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickCommentNotification
    public V2NIMMessageQuickCommentType getOperationType() {
        return this.f17327a;
    }

    @Override // com.netease.nimlib.sdk.v2.message.V2NIMMessageQuickCommentNotification
    public V2NIMMessageQuickComment getQuickComment() {
        return this.f17328b;
    }
}
