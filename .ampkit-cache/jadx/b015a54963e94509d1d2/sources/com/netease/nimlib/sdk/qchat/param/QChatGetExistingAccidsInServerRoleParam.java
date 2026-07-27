package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetExistingAccidsInServerRoleParam {

    @NonNull
    private final List<String> accids;

    @NonNull
    private final Long roleId;

    @NonNull
    private final Long serverId;

    public QChatGetExistingAccidsInServerRoleParam(@NonNull Long l, @NonNull Long l2, @NonNull List<String> list) {
        this.serverId = l;
        this.roleId = l2;
        this.accids = list;
    }

    @NonNull
    public List<String> getAccids() {
        return this.accids;
    }

    @NonNull
    public Long getRoleId() {
        return this.roleId;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }
}
