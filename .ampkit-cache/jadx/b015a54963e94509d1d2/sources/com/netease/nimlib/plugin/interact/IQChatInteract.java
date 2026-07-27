package com.netease.nimlib.plugin.interact;

import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.qchat.param.QChatPushConfigParam;

/* JADX INFO: loaded from: classes4.dex */
public interface IQChatInteract extends a {
    StatusCode getStatus();

    void updatePushConfig(l lVar, QChatPushConfigParam qChatPushConfigParam);

    void updatePushToken(String str, String str2, com.netease.nimlib.plugin.b bVar);
}
