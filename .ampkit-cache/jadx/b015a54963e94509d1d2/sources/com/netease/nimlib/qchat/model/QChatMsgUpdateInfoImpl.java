package com.netease.nimlib.qchat.model;

import android.text.TextUtils;
import com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo;
import com.qq.e.comm.managers.setting.GlobalSetting;
import org.android.agoo.message.MessageService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class QChatMsgUpdateInfoImpl implements QChatMsgUpdateInfo {
    private String env;
    private String ext;
    private String msg;
    private String operatorAccount;
    private int operatorClientType;
    private String pushContent;
    private String pushPayload;
    private Boolean routeEnable;

    public static QChatMsgUpdateInfoImpl fromProperty(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        QChatMsgUpdateInfoImpl qChatMsgUpdateInfoImpl = new QChatMsgUpdateInfoImpl();
        qChatMsgUpdateInfoImpl.setOperatorAccount(cVar.c(1));
        qChatMsgUpdateInfoImpl.setOperatorClientType(cVar.d(2));
        qChatMsgUpdateInfoImpl.setMsg(cVar.c(3));
        qChatMsgUpdateInfoImpl.setExt(cVar.c(4));
        qChatMsgUpdateInfoImpl.setPushContent(cVar.c(5));
        qChatMsgUpdateInfoImpl.setPushPayload(cVar.c(6));
        if (cVar.g(100)) {
            qChatMsgUpdateInfoImpl.setRouteEnable(Boolean.valueOf(cVar.d(100) != 0));
        }
        qChatMsgUpdateInfoImpl.setEnv(cVar.c(7));
        return qChatMsgUpdateInfoImpl;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public String getEnv() {
        return this.env;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public String getExt() {
        return this.ext;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public String getMsg() {
        return this.msg;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public String getOperatorAccount() {
        return this.operatorAccount;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public int getOperatorClientType() {
        return this.operatorClientType;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public String getPushContent() {
        return this.pushContent;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public String getPushPayload() {
        return this.pushPayload;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public Boolean getRouteEnable() {
        return this.routeEnable;
    }

    public void setEnv(String str) {
        this.env = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public void setExt(String str) {
        this.ext = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public void setMsg(String str) {
        this.msg = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public void setOperatorAccount(String str) {
        this.operatorAccount = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public void setOperatorClientType(int i) {
        this.operatorClientType = i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public void setPushContent(String str) {
        this.pushContent = str;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo
    public void setPushPayload(String str) {
        this.pushPayload = str;
    }

    public void setRouteEnable(Boolean bool) {
        this.routeEnable = bool;
    }

    public static QChatMsgUpdateInfoImpl fromProperty(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            QChatMsgUpdateInfoImpl qChatMsgUpdateInfoImpl = new QChatMsgUpdateInfoImpl();
            if (jSONObject.has("1")) {
                qChatMsgUpdateInfoImpl.setOperatorAccount(jSONObject.optString("1"));
            }
            if (jSONObject.has("2")) {
                qChatMsgUpdateInfoImpl.setOperatorClientType(jSONObject.optInt("2"));
            }
            if (jSONObject.has("3")) {
                qChatMsgUpdateInfoImpl.setMsg(jSONObject.optString("3"));
            }
            if (jSONObject.has("4")) {
                qChatMsgUpdateInfoImpl.setExt(jSONObject.optString("4"));
            }
            if (jSONObject.has("5")) {
                qChatMsgUpdateInfoImpl.setPushContent(jSONObject.optString("5"));
            }
            if (jSONObject.has(GlobalSetting.NATIVE_UNIFIED_AD)) {
                qChatMsgUpdateInfoImpl.setPushPayload(jSONObject.optString(GlobalSetting.NATIVE_UNIFIED_AD));
            }
            if (jSONObject.has(MessageService.MSG_DB_COMPLETE)) {
                qChatMsgUpdateInfoImpl.setRouteEnable(Boolean.valueOf(jSONObject.optInt(MessageService.MSG_DB_COMPLETE) != 0));
            }
            if (jSONObject.has(GlobalSetting.UNIFIED_BANNER_AD)) {
                qChatMsgUpdateInfoImpl.setEnv(jSONObject.optString(GlobalSetting.UNIFIED_BANNER_AD));
            }
            return qChatMsgUpdateInfoImpl;
        } catch (Throwable unused) {
            return null;
        }
    }
}
