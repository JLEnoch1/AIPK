package com.netease.nimlib.qchat.model;

import android.text.TextUtils;
import com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateContent;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class QChatMsgUpdateContentImpl implements QChatMsgUpdateContent {
    private String content;
    private String remoteExtension;
    private Integer serverStatus;
    private Integer subType;

    public static QChatMsgUpdateContentImpl fromProperty(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            QChatMsgUpdateContentImpl qChatMsgUpdateContentImpl = new QChatMsgUpdateContentImpl();
            if (jSONObject.has(AgooConstants.ACK_REMOVE_PACKAGE)) {
                qChatMsgUpdateContentImpl.setContent(jSONObject.optString(AgooConstants.ACK_REMOVE_PACKAGE));
            }
            if (jSONObject.has(AgooConstants.ACK_PACK_NULL)) {
                qChatMsgUpdateContentImpl.setRemoteExtension(jSONObject.optString(AgooConstants.ACK_PACK_NULL));
            }
            if (jSONObject.has("16")) {
                qChatMsgUpdateContentImpl.serverStatus = Integer.valueOf(jSONObject.optInt("16"));
            }
            if (jSONObject.has("61")) {
                qChatMsgUpdateContentImpl.subType = Integer.valueOf(jSONObject.optInt("61"));
            }
            return qChatMsgUpdateContentImpl;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateContent
    public String getContent() {
        return this.content;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateContent
    public Map<String, Object> getRemoteExtension() {
        return com.netease.nimlib.session.j.b(this.remoteExtension);
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateContent
    public Integer getServerStatus() {
        return this.serverStatus;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setRemoteExtension(String str) {
        this.remoteExtension = str;
    }

    public void setServerStatus(Integer num) {
        this.serverStatus = num;
    }
}
