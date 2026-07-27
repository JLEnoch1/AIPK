package com.netease.nimlib.sdk.qchat.result;

import com.netease.nimlib.sdk.qchat.model.QChatCommentator;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetCommentatorsResult implements Serializable {
    private final List<QChatCommentator> commentators;
    private final boolean hasMore;
    private final String pageToken;
    private final int total;

    public QChatGetCommentatorsResult(List<QChatCommentator> list, boolean z, String str, int i) {
        this.commentators = list;
        this.hasMore = z;
        this.pageToken = str;
        this.total = i;
    }

    public List<QChatCommentator> getCommentators() {
        return this.commentators;
    }

    public String getPageToken() {
        return this.pageToken;
    }

    public int getTotal() {
        return this.total;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("QChatGetCommentatorsResult{commentators.size=");
        List<QChatCommentator> list = this.commentators;
        sb.append(list == null ? "0" : Integer.valueOf(list.size()));
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", pageToken=");
        sb.append(this.pageToken);
        sb.append(", total=");
        sb.append(this.total);
        sb.append('}');
        return sb.toString();
    }
}
