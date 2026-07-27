package com.netease.nimlib.sdk.qchat.result;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatCheckPermissionResult implements Serializable {
    private final boolean hasPermission;

    public QChatCheckPermissionResult(boolean z) {
        this.hasPermission = z;
    }

    public boolean isHasPermission() {
        return this.hasPermission;
    }

    public String toString() {
        return "QChatCheckPermissionResult{hasPermission=" + this.hasPermission + '}';
    }
}
