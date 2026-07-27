package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatMessageQuickCommentDetail;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetQuickCommentsResult implements Serializable {
    private final Map<Long, QChatMessageQuickCommentDetail> messageQuickCommentDetailMap;

    public QChatGetQuickCommentsResult(Map<Long, QChatMessageQuickCommentDetail> map) {
        this.messageQuickCommentDetailMap = map;
    }

    public Map<Long, QChatMessageQuickCommentDetail> getMessageQuickCommentDetailMap() {
        return this.messageQuickCommentDetailMap;
    }

    public String toString() {
        return "QChatGetQuickCommentsResult{messageQuickCommentDetailMap=" + this.messageQuickCommentDetailMap + '}';
    }
}
