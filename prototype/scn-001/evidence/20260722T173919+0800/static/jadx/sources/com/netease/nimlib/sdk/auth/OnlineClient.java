package com.netease.nimlib.sdk.auth;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface OnlineClient extends Serializable {
    String getClientIp();

    int getClientType();

    int getCustomClientType();

    String getCustomTag();

    long getLoginTime();

    String getOs();
}
