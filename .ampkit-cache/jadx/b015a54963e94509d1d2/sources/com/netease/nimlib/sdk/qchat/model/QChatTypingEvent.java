package com.netease.nimlib.sdk.qchat.model;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatTypingEvent extends Serializable {
    long getChannelId();

    Map<String, Object> getExtension();

    String getFromAccount();

    String getFromNick();

    long getServerId();

    long getTime();
}
