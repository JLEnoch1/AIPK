package com.netease.nimlib.sdk.v2.chatroom.config;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMChatroomMessageConfig implements Serializable {
    private Boolean highPriority;
    private Boolean historyEnabled;

    public V2NIMChatroomMessageConfig() {
    }

    public boolean isHighPriority() {
        Boolean bool = this.highPriority;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isHistoryEnabled() {
        Boolean bool = this.historyEnabled;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public void setHighPriority(Boolean bool) {
        this.highPriority = bool;
    }

    public void setHistoryEnabled(boolean z) {
        this.historyEnabled = Boolean.valueOf(z);
    }

    public V2NIMChatroomMessageConfig(Boolean bool) {
        this.historyEnabled = bool;
    }
}
