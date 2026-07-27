package com.netease.nimlib.sdk.qchat.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatMessageQuickCommentDetail extends Serializable {
    Long getChannelId();

    List<QChatQuickCommentDetail> getDetails();

    long getLastUpdateTime();

    Long getMsgIdServer();

    Long getServerId();

    int getTotalCount();
}
