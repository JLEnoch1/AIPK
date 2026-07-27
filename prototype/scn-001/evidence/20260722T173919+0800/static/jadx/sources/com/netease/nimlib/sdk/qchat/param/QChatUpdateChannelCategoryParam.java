package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatChannelMode;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateChannelCategoryParam {

    @NonNull
    private final Long categoryId;
    private String custom;
    private String name;
    private QChatChannelMode viewMode;

    public QChatUpdateChannelCategoryParam(long j) {
        this.categoryId = Long.valueOf(j);
    }

    @NonNull
    public Long getCategoryId() {
        return this.categoryId;
    }

    public String getCustom() {
        return this.custom;
    }

    public String getName() {
        return this.name;
    }

    public QChatChannelMode getViewMode() {
        return this.viewMode;
    }

    public void setCustom(String str) {
        this.custom = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setViewMode(QChatChannelMode qChatChannelMode) {
        this.viewMode = qChatChannelMode;
    }
}
