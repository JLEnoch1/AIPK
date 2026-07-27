package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.model.QChatMessageAntiSpamOption;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateMessageParam {
    private QChatMessageAntiSpamOption antiSpamOption;
    private String body;

    @NonNull
    private final Long channelId;
    private Map<String, Object> extension;

    @NonNull
    private final Long msgIdServer;

    @NonNull
    private final Long serverId;
    private Integer serverStatus;
    private Integer subType;

    @NonNull
    private final Long time;

    @NonNull
    private final QChatUpdateParam updateParam;

    public QChatUpdateMessageParam(@NonNull QChatUpdateParam qChatUpdateParam, long j, long j2, long j3, long j4) {
        this.updateParam = qChatUpdateParam;
        this.serverId = Long.valueOf(j);
        this.channelId = Long.valueOf(j2);
        this.time = Long.valueOf(j3);
        this.msgIdServer = Long.valueOf(j4);
    }

    public QChatMessageAntiSpamOption getAntiSpamOption() {
        return this.antiSpamOption;
    }

    public String getBody() {
        return this.body;
    }

    @NonNull
    public Long getChannelId() {
        return this.channelId;
    }

    public Map<String, Object> getExtension() {
        return this.extension;
    }

    @NonNull
    public Long getMsgIdServer() {
        return this.msgIdServer;
    }

    @NonNull
    public Long getServerId() {
        return this.serverId;
    }

    public Integer getServerStatus() {
        return this.serverStatus;
    }

    public Integer getSubType() {
        return this.subType;
    }

    @NonNull
    public Long getTime() {
        return this.time;
    }

    @NonNull
    public QChatUpdateParam getUpdateParam() {
        return this.updateParam;
    }

    public void setAntiSpamOption(QChatMessageAntiSpamOption qChatMessageAntiSpamOption) {
        this.antiSpamOption = qChatMessageAntiSpamOption;
    }

    public void setBody(String str) {
        this.body = str;
    }

    public void setExtension(Map<String, Object> map) {
        this.extension = map;
    }

    public void setServerStatus(Integer num) {
        this.serverStatus = num;
    }

    public void setSubType(Integer num) {
        this.subType = num;
    }
}
