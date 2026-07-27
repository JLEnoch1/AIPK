package com.netease.nimlib.sdk.qchat.result;

import androidx.annotation.NonNull;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateServerRolePrioritiesResult implements Serializable {

    @NonNull
    private final Map<Long, Long> roleIdPriorityMap;

    public QChatUpdateServerRolePrioritiesResult(Map<Long, Long> map) {
        if (map == null) {
            this.roleIdPriorityMap = new HashMap();
        } else {
            this.roleIdPriorityMap = map;
        }
    }

    @NonNull
    public Map<Long, Long> getRoleIdPriorityMap() {
        return this.roleIdPriorityMap;
    }

    public String toString() {
        return "QChatUpdateServerRolePrioritiesResult{roleIdPriorityMap=" + this.roleIdPriorityMap + '}';
    }
}
