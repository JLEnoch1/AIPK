package com.netease.nimlib.sdk.qchat.model;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface QChatQuickCommentDetail extends Serializable {
    int getCount();

    long getCreateTime();

    List<String> getSeveralAccids();

    int getType();

    boolean hasSelf();
}
