package com.netease.nimlib.sdk.msg.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class CustomMessageConfig implements Serializable {
    public static final String KEY_ENABLE_HISTORY = "KEY_ENABLE_HISTORY";
    public static final String KEY_ENABLE_PERSIST = "KEY_ENABLE_PERSIST";
    public static final String KEY_ENABLE_PUSH = "KEY_ENABLE_PUSH";
    public static final String KEY_ENABLE_PUSH_NICK = "KEY_ENABLE_PUSH_NICK";
    public static final String KEY_ENABLE_ROAMING = "KEY_ENABLE_ROAMING";
    public static final String KEY_ENABLE_ROUTE = "KEY_ENABLE_ROUTE";
    public static final String KEY_ENABLE_SELF_SYNC = "KEY_ENABLE_SELF_SYNC";
    public static final String KEY_ENABLE_UNREAD_COUNT = "KEY_ENABLE_UNREAD_COUNT";
    public static final String KEY_V2_CONVERSATION_UPDATE_ENABLED = "KEY_V2_CONVERSATION_UPDATE_ENABLED";
    public static final String KEY_V2_ROUTE_ENV = "KEY_V2_ROUTE_ENV";
    public boolean enableHistory = true;
    public boolean enableRoaming = true;
    public boolean enableSelfSync = true;
    public boolean enablePush = true;
    public boolean enablePushNick = true;
    public boolean enableUnreadCount = true;
    public boolean enableRoute = true;
    public boolean enablePersist = true;
}
