package com.netease.nimlib.sdk.msg.model;

import android.text.TextUtils;
import com.netease.nimlib.log.c.b.a;
import com.netease.nimlib.sdk.msg.attachment.NotificationAttachmentWithExtension;
import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SystemMessage implements Serializable {
    private static final String TAG = "SystemMessage";
    private String attach;
    private Object attachObject;
    private String content;
    private String customInfo;
    private String fromAccount;
    private long messageId;
    private String messageServerId;
    private SystemMessageStatus status;
    private String targetId;
    private long time;
    private SystemMessageType type;
    private boolean unread;

    public String getAttach() {
        return this.attach;
    }

    public Object getAttachObject() {
        return this.attachObject;
    }

    public String getContent() {
        return this.content;
    }

    public String getCustomInfo() {
        return this.customInfo;
    }

    public String getFromAccount() {
        return this.fromAccount;
    }

    public long getMessageId() {
        return this.messageId;
    }

    public String getMessageServerId() {
        return this.messageServerId;
    }

    public SystemMessageStatus getStatus() {
        return this.status;
    }

    public String getTargetId() {
        return this.targetId;
    }

    public long getTime() {
        return this.time;
    }

    public SystemMessageType getType() {
        return this.type;
    }

    public boolean isUnread() {
        return this.unread;
    }

    public void setAttach(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                this.customInfo = new JSONObject(str).optString(NotificationAttachmentWithExtension.TAG_ATTACH);
            } catch (JSONException e) {
                e.printStackTrace();
                a.d(TAG, "get custom info err , attach = " + str, e);
            }
        }
        this.attach = str;
    }

    public void setAttachObject(Object obj) {
        this.attachObject = obj;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setFromAccount(String str) {
        this.fromAccount = str;
    }

    public void setMessageId(long j) {
        this.messageId = j;
    }

    public void setMessageServerId(String str) {
        this.messageServerId = str;
    }

    public void setStatus(SystemMessageStatus systemMessageStatus) {
        this.status = systemMessageStatus;
    }

    public void setTargetId(String str) {
        this.targetId = str;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setType(int i) {
        this.type = SystemMessageType.typeOfValue(i);
    }

    public void setUnread(boolean z) {
        this.unread = z;
    }
}
