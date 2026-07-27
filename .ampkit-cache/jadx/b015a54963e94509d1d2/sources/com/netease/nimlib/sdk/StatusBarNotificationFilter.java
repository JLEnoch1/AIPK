package com.netease.nimlib.sdk;

import com.netease.nimlib.sdk.msg.model.IMMessage;

/* JADX INFO: loaded from: classes4.dex */
public interface StatusBarNotificationFilter {

    public enum FilterPolicy {
        PERMIT,
        DEFAULT,
        DENY
    }

    FilterPolicy apply(IMMessage iMMessage);
}
