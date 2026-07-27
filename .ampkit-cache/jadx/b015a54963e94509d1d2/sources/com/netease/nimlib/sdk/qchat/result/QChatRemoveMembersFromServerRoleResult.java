package com.netease.nimlib.sdk.qchat.result;

import androidx.annotation.NonNull;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatRemoveMembersFromServerRoleResult implements Serializable {
    private List<String> failedAccids;
    private List<String> successAccids;

    public QChatRemoveMembersFromServerRoleResult(List<String> list, List<String> list2) {
        if (list != null) {
            this.successAccids = new ArrayList(list);
        } else {
            this.successAccids = new ArrayList(0);
        }
        if (list2 != null) {
            this.failedAccids = new ArrayList(list2);
        } else {
            this.failedAccids = new ArrayList(0);
        }
    }

    @NonNull
    public List<String> getFailedAccids() {
        return this.failedAccids;
    }

    @NonNull
    public List<String> getSuccessAccids() {
        return this.successAccids;
    }

    public String toString() {
        return "QChatRemoveMembersFromServerRoleResult{accids=" + this.successAccids + ",failedAccids=" + this.failedAccids + '}';
    }
}
