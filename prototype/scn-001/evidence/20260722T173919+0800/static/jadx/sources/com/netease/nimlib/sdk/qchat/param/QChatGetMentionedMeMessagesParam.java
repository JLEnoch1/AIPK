package com.netease.nimlib.sdk.qchat.param;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetMentionedMeMessagesParam {
    private long channelId;
    private Integer limit;
    private long serverId;
    private Long timetag;

    public QChatGetMentionedMeMessagesParam(long j, long j2) {
        this.serverId = j;
        this.channelId = j2;
    }

    public long getChannelId() {
        return this.channelId;
    }

    public Integer getLimit() {
        return this.limit;
    }

    public long getServerId() {
        return this.serverId;
    }

    public Long getTimetag() {
        return this.timetag;
    }

    public boolean isValid() {
        return this.serverId > 0 && this.channelId > 0;
    }

    public void setLimit(Integer num) {
        this.limit = num;
    }

    public void setTimetag(Long l) {
        this.timetag = l;
    }
}
