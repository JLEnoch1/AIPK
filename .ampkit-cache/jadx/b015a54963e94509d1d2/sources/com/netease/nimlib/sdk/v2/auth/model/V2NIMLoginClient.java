package com.netease.nimlib.sdk.v2.auth.model;

import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientType;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMLoginClient {
    String getClientId();

    int getCustomClientType();

    String getCustomTag();

    String getOs();

    long getTimestamp();

    V2NIMLoginClientType getType();
}
