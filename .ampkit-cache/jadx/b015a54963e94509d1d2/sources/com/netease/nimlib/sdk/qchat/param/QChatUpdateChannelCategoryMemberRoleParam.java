package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleOption;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleResource;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateChannelCategoryMemberRoleParam {

    @NonNull
    private final String accid;

    @NonNull
    private final Long categoryId;

    @NonNull
    private final Map<QChatRoleResource, QChatRoleOption> resourceAuths;

    @NonNull
    private final Long serverId;

    public QChatUpdateChannelCategoryMemberRoleParam(long j, long j2, @NonNull String str, @NonNull Map<QChatRoleResource, QChatRoleOption> map) {
        this.serverId = Long.valueOf(j);
        this.accid = str;
        this.categoryId = Long.valueOf(j2);
        this.resourceAuths = map;
    }

    @NonNull
    public String getAccid() {
        return this.accid;
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
    }

    @NonNull
    public Map<QChatRoleResource, QChatRoleOption> getResourceAuths() {
        return this.resourceAuths;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
