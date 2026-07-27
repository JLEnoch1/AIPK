package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSystemNotificationType;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class QChatUpdateSystemNotificationParam {
    private String body;
    private Map<String, Object> extension;

    @NonNull
    private final Long msgIdServer;
    private Integer status;

    @NonNull
    private final QChatSystemNotificationType type;

    @NonNull
    private final QChatUpdateParam updateParam;

    public QChatUpdateSystemNotificationParam(@NonNull QChatUpdateParam qChatUpdateParam, long j, QChatSystemNotificationType qChatSystemNotificationType) {
        this.updateParam = qChatUpdateParam;
        this.msgIdServer = Long.valueOf(j);
        this.type = qChatSystemNotificationType;
    }

    public String getBody() {
        return this.body;
    }

    public Map<String, Object> getExtension() {
        return this.extension;
    }

    @NonNull
    public Long getMsgIdServer() {
        return this.msgIdServer;
    }

    public Integer getStatus() {
        return this.status;
    }

    @NonNull
    public QChatSystemNotificationType getType() {
        return this.type;
    }

    @NonNull
    public QChatUpdateParam getUpdateParam() {
        return this.updateParam;
    }

    public void setBody(String str) {
        this.body = str;
    }

    public void setExtension(Map<String, Object> map) {
        this.extension = map;
    }

    public void setStatus(Integer num) {
        this.status = num;
    }
}
