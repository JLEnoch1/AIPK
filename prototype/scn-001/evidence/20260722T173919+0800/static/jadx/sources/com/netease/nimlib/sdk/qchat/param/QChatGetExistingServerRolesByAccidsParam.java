package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetExistingServerRolesByAccidsParam {

    @NonNull
    private final List<String> accids;

    @NonNull
    private final Long serverId;

    public QChatGetExistingServerRolesByAccidsParam(@NonNull Long l, @NonNull List<String> list) {
        this.serverId = l;
        this.accids = list;
    }

    @NonNull
    public List<String> getAccids() {
        return this.accids;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    public String toString() {
        return "QChatGetExistingServerRolesByAccidsParam{serverId=" + this.serverId + ", accids=" + this.accids + '}';
    }
}
