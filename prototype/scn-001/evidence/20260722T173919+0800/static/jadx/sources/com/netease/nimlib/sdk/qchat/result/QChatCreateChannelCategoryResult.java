package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatChannelCategory;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatCreateChannelCategoryResult implements Serializable {
    private final QChatChannelCategory category;

    public QChatCreateChannelCategoryResult(QChatChannelCategory qChatChannelCategory) {
        this.category = qChatChannelCategory;
    }

    public QChatChannelCategory getCategory() {
        return this.category;
    }

    public String toString() {
        return "QChatCreateChannelResult{category=" + this.category + '}';
    }
}
